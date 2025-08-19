package anet.channel;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import anet.channel.entity.ConnType;
import anet.channel.session.TnetSpdySession;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.StrategyCenter;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.HttpUrl;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public class SessionRequest {
    public volatile boolean a;
    public volatile Session b;
    public volatile boolean c;
    public String d;
    public String e;
    public SessionCenter f;
    public e g;
    public SessionInfo h;
    public volatile Future i;
    public final HashMap<SessionGetCallback, c> j = new HashMap<>();
    public Object k = new Object();

    public interface IConnCb {
        void onDisConnect(Session session, long j, int i);

        void onFailed(Session session, long j, int i, int i2);

        void onSuccess(Session session, long j);
    }

    public String a() {
        return this.d;
    }

    private List<anet.channel.entity.a> a(List<IConnStrategy> list, String str) {
        if (list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            IConnStrategy iConnStrategy = list.get(i2);
            int retryTimes = iConnStrategy.getRetryTimes();
            for (int i3 = 0; i3 <= retryTimes; i3++) {
                i++;
                String strA = a();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_");
                sb.append(i);
                anet.channel.entity.a aVar = new anet.channel.entity.a(strA, StringBuilderCache.release(sb), iConnStrategy);
                aVar.b = i3;
                aVar.c = retryTimes;
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, anet.channel.entity.a aVar, IConnCb iConnCb, String str) {
        ConnType connTypeC = aVar.c();
        if (context == null || connTypeC.isHttpType()) {
            ALog.e("awcn.SessionRequest", "create connection error!", str, "Host", a(), "Type", aVar.c(), "IP", aVar.a(), "Port", Integer.valueOf(aVar.b()), "heartbeat", Integer.valueOf(aVar.g()), "session", this.b);
            return;
        }
        TnetSpdySession tnetSpdySession = new TnetSpdySession(context, aVar);
        tnetSpdySession.initConfig(this.f.b);
        tnetSpdySession.initSessionInfo(this.h);
        tnetSpdySession.setTnetPublicKey(this.f.d.b(this.e));
        this.b = tnetSpdySession;
        ALog.i("awcn.SessionRequest", "create connection...", str, "Host", a(), "Type", aVar.c(), "IP", aVar.a(), "Port", Integer.valueOf(aVar.b()), "heartbeat", Integer.valueOf(aVar.g()), "session", this.b);
        a(this.b, iConnCb, System.currentTimeMillis());
        this.b.connect();
    }

    public void a(String str) {
        ALog.d("awcn.SessionRequest", "reCreateSession", str, "host", this.d);
        b(true);
    }

    public int b() {
        Session session = this.b;
        if (session != null) {
            return session.j.getType();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        a(false);
        synchronized (this.k) {
            this.k.notifyAll();
        }
    }

    public class b implements Runnable {
        public CallbackRunnable _d_p;
        public String a;

        @Override // java.lang.Runnable
        public void run() {
            if (SessionRequest.this.a) {
                ALog.e("awcn.SessionRequest", "Connecting timeout!!! reset status!", this.a, new Object[0]);
                if (SessionRequest.this.b != null) {
                    SessionRequest.this.b.s = false;
                    SessionRequest.this.b.close();
                }
                SessionRequest.this.a(false);
            }
        }

        public b(String str) {
            this.a = str;
        }
    }

    public class c implements Runnable {
        public CallbackRunnable _d_p;
        public SessionGetCallback a;
        public AtomicBoolean b = new AtomicBoolean(false);

        @Override // java.lang.Runnable
        public void run() {
            if (this.b.compareAndSet(false, true)) {
                ALog.e("awcn.SessionRequest", "get session timeout", null, new Object[0]);
                synchronized (SessionRequest.this.j) {
                    SessionRequest.this.j.remove(this.a);
                }
                this.a.onSessionGetFail();
            }
        }

        public c(SessionGetCallback sessionGetCallback) {
            this.a = sessionGetCallback;
        }
    }

    public class a implements IConnCb {
        public boolean a;
        public Context c;
        public List<anet.channel.entity.a> d;
        public anet.channel.entity.a e;

        @Override // anet.channel.SessionRequest.IConnCb
        public void onSuccess(Session session, long j) {
            ALog.d("awcn.SessionRequest", "Connect Success", this.e.h(), "session", session, "host", SessionRequest.this.a());
            try {
                try {
                } catch (Exception e) {
                    ALog.e("awcn.SessionRequest", "[onSuccess]:", this.e.h(), e, new Object[0]);
                }
                if (SessionRequest.this.c) {
                    SessionRequest.this.c = false;
                    session.close(false);
                    return;
                }
                SessionRequest.this.g.a(SessionRequest.this, session);
                synchronized (SessionRequest.this.j) {
                    for (Map.Entry entry : SessionRequest.this.j.entrySet()) {
                        c cVar = (c) entry.getValue();
                        if (cVar.b.compareAndSet(false, true)) {
                            ThreadPoolExecutorFactory.removeScheduleTask(cVar);
                            ((SessionGetCallback) entry.getKey()).onSessionGetSuccess(session);
                        }
                    }
                    SessionRequest.this.j.clear();
                }
            } finally {
                SessionRequest.this.c();
            }
        }

        @Override // anet.channel.SessionRequest.IConnCb
        public void onDisConnect(Session session, long j, int i) {
            boolean zIsAppBackground = GlobalAppRuntimeInfo.isAppBackground();
            ALog.d("awcn.SessionRequest", "Connect Disconnect", this.e.h(), "session", session, "host", SessionRequest.this.a(), "appIsBg", Boolean.valueOf(zIsAppBackground), "isHandleFinish", Boolean.valueOf(this.a));
            SessionRequest.this.g.b(SessionRequest.this, session);
            if (this.a) {
                return;
            }
            this.a = true;
            if (!session.r) {
                return;
            }
            if (zIsAppBackground && (SessionRequest.this.h == null || !SessionRequest.this.h.isAccs)) {
                ALog.e("awcn.SessionRequest", "[onDisConnect]app background, don't Recreate", this.e.h(), "session", session);
            } else {
                if (!NetworkStatusHelper.isConnected()) {
                    ALog.e("awcn.SessionRequest", "[onDisConnect]no network, don't Recreate", this.e.h(), "session", session);
                    return;
                }
                try {
                    ALog.d("awcn.SessionRequest", "session disconnected, try to recreate session", this.e.h(), new Object[0]);
                    ThreadPoolExecutorFactory.submitScheduledTask(new i(this, session), (long) (Math.random() * 10000), TimeUnit.MILLISECONDS);
                } catch (Exception unused) {
                }
            }
        }

        public a(Context context, List<anet.channel.entity.a> list, anet.channel.entity.a aVar) {
            this.c = context;
            this.d = list;
            this.e = aVar;
        }

        @Override // anet.channel.SessionRequest.IConnCb
        public void onFailed(Session session, long j, int i, int i2) {
            if (ALog.isPrintLog(1)) {
                ALog.d("awcn.SessionRequest", "Connect failed", this.e.h(), "session", session, "host", SessionRequest.this.a(), "isHandleFinish", Boolean.valueOf(this.a));
            }
            if (SessionRequest.this.c) {
                SessionRequest.this.c = false;
                return;
            }
            if (this.a) {
                return;
            }
            this.a = true;
            SessionRequest.this.g.b(SessionRequest.this, session);
            if (!session.s || !NetworkStatusHelper.isConnected() || this.d.isEmpty()) {
                SessionRequest.this.c();
                synchronized (SessionRequest.this.j) {
                    for (Map.Entry entry : SessionRequest.this.j.entrySet()) {
                        c cVar = (c) entry.getValue();
                        if (cVar.b.compareAndSet(false, true)) {
                            ThreadPoolExecutorFactory.removeScheduleTask(cVar);
                            ((SessionGetCallback) entry.getKey()).onSessionGetFail();
                        }
                    }
                    SessionRequest.this.j.clear();
                }
                return;
            }
            if (ALog.isPrintLog(1)) {
                ALog.d("awcn.SessionRequest", "use next connInfo to create session", this.e.h(), "host", SessionRequest.this.a());
            }
            anet.channel.entity.a aVar = this.e;
            if (aVar.b == aVar.c && (i2 == -2003 || i2 == -2410)) {
                ListIterator<anet.channel.entity.a> listIterator = this.d.listIterator();
                while (listIterator.hasNext()) {
                    if (session.getIp().equals(listIterator.next().a.getIp())) {
                        listIterator.remove();
                    }
                }
            }
            if (anet.channel.strategy.a.a.a(session.getIp())) {
                ListIterator<anet.channel.entity.a> listIterator2 = this.d.listIterator();
                while (listIterator2.hasNext()) {
                    if (anet.channel.strategy.a.a.a(listIterator2.next().a.getIp())) {
                        listIterator2.remove();
                    }
                }
            }
            if (this.d.isEmpty()) {
                SessionRequest.this.c();
                synchronized (SessionRequest.this.j) {
                    for (Map.Entry entry2 : SessionRequest.this.j.entrySet()) {
                        c cVar2 = (c) entry2.getValue();
                        if (cVar2.b.compareAndSet(false, true)) {
                            ThreadPoolExecutorFactory.removeScheduleTask(cVar2);
                            ((SessionGetCallback) entry2.getKey()).onSessionGetFail();
                        }
                    }
                    SessionRequest.this.j.clear();
                }
                return;
            }
            anet.channel.entity.a aVarRemove = this.d.remove(0);
            SessionRequest sessionRequest = SessionRequest.this;
            Context context = this.c;
            sessionRequest.a(context, aVarRemove, sessionRequest.new a(context, this.d, aVarRemove), aVarRemove.h());
        }
    }

    public void a(boolean z) {
        this.a = z;
        if (!z) {
            if (this.i != null) {
                this.i.cancel(true);
                this.i = null;
            }
            this.b = null;
        }
    }

    public void b(boolean z) {
        ALog.d("awcn.SessionRequest", "closeSessions", this.f.a, "host", this.d, "autoCreate", Boolean.valueOf(z));
        if (!z && this.b != null) {
            this.b.s = false;
            this.b.close(false);
        }
        List<Session> listA = this.g.a(this);
        if (listA != null) {
            for (Session session : listA) {
                if (session != null) {
                    session.close(z);
                }
            }
        }
    }

    public void a(long j) {
        ALog.d("awcn.SessionRequest", "[await]", null, "timeoutMs", Long.valueOf(j));
        if (j <= 0) {
            return;
        }
        synchronized (this.k) {
            long jCurrentTimeMillis = System.currentTimeMillis() + j;
            while (this.a) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (jCurrentTimeMillis2 >= jCurrentTimeMillis) {
                    break;
                } else {
                    this.k.wait(jCurrentTimeMillis - jCurrentTimeMillis2);
                }
            }
            if (this.a) {
                throw new TimeoutException();
            }
        }
    }

    public SessionRequest(String str, SessionCenter sessionCenter) {
        this.d = str;
        String strSubstring = str.substring(str.indexOf("://") + 3);
        this.e = strSubstring;
        this.f = sessionCenter;
        this.h = sessionCenter.d.a(strSubstring);
        this.g = sessionCenter.c;
    }

    private List<IConnStrategy> a(int i, String str) {
        HttpUrl httpUrl;
        List<IConnStrategy> listEmptyList = Collections.emptyList();
        try {
            httpUrl = HttpUrl.parse(a());
        } catch (Throwable th) {
            ALog.e("awcn.SessionRequest", "", str, th, new Object[0]);
        }
        if (httpUrl == null) {
            return listEmptyList;
        }
        listEmptyList = StrategyCenter.getInstance().getConnStrategyListByHost(httpUrl.host());
        if (!listEmptyList.isEmpty()) {
            boolean zEqualsIgnoreCase = "https".equalsIgnoreCase(httpUrl.scheme());
            boolean zA = anet.channel.util.a.a();
            ListIterator<IConnStrategy> listIterator = listEmptyList.listIterator();
            while (listIterator.hasNext()) {
                IConnStrategy next = listIterator.next();
                ConnType connTypeValueOf = ConnType.valueOf(next.getProtocol());
                if (connTypeValueOf != null) {
                    if (connTypeValueOf.isSSL() != zEqualsIgnoreCase || (i != anet.channel.entity.c.c && connTypeValueOf.getType() != i)) {
                        listIterator.remove();
                    } else if (zA && anet.channel.strategy.a.a.a(next.getIp())) {
                        listIterator.remove();
                    }
                }
            }
        }
        if (ALog.isPrintLog(1)) {
            ALog.d("awcn.SessionRequest", "[getAvailStrategy]", str, "strategies", listEmptyList);
            return listEmptyList;
        }
        return listEmptyList;
    }

    private void a(Session session, IConnCb iConnCb, long j) {
        if (iConnCb == null) {
            return;
        }
        session.registerEventcb(4095, new f(this, iConnCb, j));
        session.registerEventcb(1792, new g(this, session));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Session session, int i, String str) {
        b(session, i, str);
        c(session, i, str);
    }

    private void b(Session session, int i, String str) {
        SessionInfo sessionInfo;
        Context context = GlobalAppRuntimeInfo.getContext();
        if (context != null && (sessionInfo = this.h) != null && sessionInfo.isAccs) {
            ALog.e("awcn.SessionRequest", "sendConnectInfoToAccsByService", null, new Object[0]);
            try {
                Intent intent = new Intent("com.taobao.accs.intent.action.RECEIVE");
                intent.setPackage(context.getPackageName());
                intent.setClassName(context, "com.taobao.accs.data.MsgDistributeService");
                intent.putExtra(MiPushCommandMessage.KEY_COMMAND, 103);
                intent.putExtra("host", session.getHost());
                intent.putExtra("is_center_host", true);
                boolean zIsAvailable = session.isAvailable();
                if (!zIsAvailable) {
                    intent.putExtra("errorCode", i);
                    intent.putExtra("errorDetail", str);
                }
                intent.putExtra("connect_avail", zIsAvailable);
                intent.putExtra("type_inapp", true);
                if (Build.VERSION.SDK_INT >= 26) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context, intent, new h(this, intent, context), 1);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
                }
            } catch (Throwable th) {
                ALog.e("awcn.SessionRequest", "sendConnectInfoToAccsByService", null, th, new Object[0]);
            }
        }
    }

    private void c(Session session, int i, String str) {
        SessionInfo sessionInfo = this.h;
        if (sessionInfo != null && sessionInfo.isAccs) {
            ALog.e("awcn.SessionRequest", "sendConnectInfoToAccsByCallBack", null, new Object[0]);
            Intent intent = new Intent("com.taobao.ACCS_CONNECT_INFO");
            intent.putExtra(MiPushCommandMessage.KEY_COMMAND, 103);
            intent.putExtra("host", session.getHost());
            intent.putExtra("is_center_host", true);
            boolean zIsAvailable = session.isAvailable();
            if (!zIsAvailable) {
                intent.putExtra("errorCode", i);
                intent.putExtra("errorDetail", str);
            }
            intent.putExtra("connect_avail", zIsAvailable);
            intent.putExtra("type_inapp", true);
            this.f.e.notifyListener(intent);
        }
    }

    public synchronized void a(Context context, int i, String str, SessionGetCallback sessionGetCallback, long j) {
        Session sessionA = this.g.a(this, i);
        if (sessionA != null) {
            ALog.d("awcn.SessionRequest", "Available Session exist!!!", str, new Object[0]);
            if (sessionGetCallback != null) {
                sessionGetCallback.onSessionGetSuccess(sessionA);
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = anet.channel.util.c.a(null);
        }
        ALog.d("awcn.SessionRequest", "SessionRequest start", str, "host", this.d, "type", Integer.valueOf(i));
        if (this.a) {
            ALog.d("awcn.SessionRequest", "session connecting", str, "host", a());
            if (sessionGetCallback != null) {
                if (b() == i) {
                    c cVar = new c(sessionGetCallback);
                    synchronized (this.j) {
                        this.j.put(sessionGetCallback, cVar);
                    }
                    ThreadPoolExecutorFactory.submitScheduledTask(cVar, j, TimeUnit.MILLISECONDS);
                } else {
                    sessionGetCallback.onSessionGetFail();
                }
            }
            return;
        }
        a(true);
        this.i = ThreadPoolExecutorFactory.submitScheduledTask(new b(str), 45L, TimeUnit.SECONDS);
        if (!NetworkStatusHelper.isConnected()) {
            if (ALog.isPrintLog(1)) {
                ALog.d("awcn.SessionRequest", "network is not available, can't create session", str, "isConnected", Boolean.valueOf(NetworkStatusHelper.isConnected()));
            }
            c();
            throw new RuntimeException("no network");
        }
        List<IConnStrategy> listA = a(i, str);
        if (!listA.isEmpty()) {
            List<anet.channel.entity.a> listA2 = a(listA, str);
            try {
                anet.channel.entity.a aVarRemove = listA2.remove(0);
                a(context, aVarRemove, new a(context, listA2, aVarRemove), aVarRemove.h());
                if (sessionGetCallback != null) {
                    c cVar2 = new c(sessionGetCallback);
                    synchronized (this.j) {
                        this.j.put(sessionGetCallback, cVar2);
                    }
                    ThreadPoolExecutorFactory.submitScheduledTask(cVar2, j, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable unused) {
                c();
            }
            return;
        }
        ALog.i("awcn.SessionRequest", "no avalible strategy, can't create session", str, "host", this.d, "type", Integer.valueOf(i));
        c();
        throw new NoAvailStrategyException("no avalible strategy");
    }
}
