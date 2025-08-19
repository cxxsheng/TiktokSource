package anet.channel;

import android.content.Context;
import anet.channel.entity.ConnType;
import anet.channel.entity.EventCb;
import anet.channel.request.Cancelable;
import anet.channel.request.Request;
import anet.channel.strategy.IConnStrategy;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import com.GlobalProxyLancet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public abstract class Session implements Comparable<Session> {
    public static ExecutorService v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public Context a;
    public String c;
    public String d;
    public String e;
    public String f;
    public int g;
    public String h;
    public int i;
    public ConnType j;
    public IConnStrategy k;
    public boolean l;
    public Runnable n;
    public final String o;
    public int p;
    public int q;
    public Future<?> u;
    public Map<EventCb, Integer> b = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public boolean f5102t = false;

    /* renamed from: m, reason: collision with root package name */
    public int f5101m = 6;
    public boolean r = false;
    public boolean s = true;

    public abstract Runnable a();

    public void b() {
    }

    public abstract void close();

    public void connect() {
    }

    public abstract boolean isAvailable();

    public void ping(boolean z) {
    }

    public void ping(boolean z, int i) {
    }

    public abstract Cancelable request(Request request, RequestCb requestCb);

    public void sendCustomFrame(int i, byte[] bArr, int i2) {
    }

    public IConnStrategy getConnStrategy() {
        return this.k;
    }

    public ConnType getConnType() {
        return this.j;
    }

    public String getHost() {
        return this.c;
    }

    public String getIp() {
        return this.e;
    }

    public int getPort() {
        return this.g;
    }

    public String getRealHost() {
        return this.d;
    }

    public void c() {
        Future<?> future;
        if (this.n != null && (future = this.u) != null) {
            future.cancel(true);
        }
    }

    public String toString() {
        return "Session@[" + this.o + '|' + this.j + ']';
    }

    public static class a {
        public static final String[] a = {"CONNECTED", "CONNECTING", "CONNETFAIL", "AUTHING", "AUTH_SUCC", "AUTH_FAIL", "DISCONNECTED", "DISCONNECTING"};

        public static String a(int i) {
            return a[i];
        }
    }

    public void close(boolean z) {
        this.r = z;
        close();
    }

    @Override // java.lang.Comparable
    public int compareTo(Session session) {
        return ConnType.compare(this.j, session.j);
    }

    public void a(int i) {
        if (this.n == null) {
            this.n = a();
        }
        c();
        Runnable runnable = this.n;
        if (runnable != null) {
            this.u = ThreadPoolExecutorFactory.submitScheduledTask(runnable, i, TimeUnit.MILLISECONDS);
        }
    }

    public void a(int i, anet.channel.entity.b bVar) {
        v.submit(new b(this, i, bVar));
    }

    public void registerEventcb(int i, EventCb eventCb) {
        Map<EventCb, Integer> map = this.b;
        if (map != null) {
            map.put(eventCb, Integer.valueOf(i));
        }
    }

    public Session(Context context, anet.channel.entity.a aVar) {
        boolean z = false;
        this.l = false;
        this.a = context;
        String strA = aVar.a();
        this.e = strA;
        this.f = strA;
        this.g = aVar.b();
        this.j = aVar.c();
        String strF = aVar.f();
        this.c = strF;
        this.d = strF.substring(strF.indexOf("://") + 3);
        this.q = aVar.e();
        this.p = aVar.d();
        IConnStrategy iConnStrategy = aVar.a;
        this.k = iConnStrategy;
        if (iConnStrategy != null && iConnStrategy.getIpType() == -1) {
            z = true;
        }
        this.l = z;
        this.o = aVar.h();
    }

    public synchronized void b(int i, anet.channel.entity.b bVar) {
        ALog.e("awcn.Session", "notifyStatus", this.o, "status", a.a(i));
        if (i == this.f5101m) {
            ALog.i("awcn.Session", "ignore notifyStatus", this.o, new Object[0]);
            return;
        }
        this.f5101m = i;
        if (i != 0) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6) {
                            b();
                            if (!this.f5102t) {
                                a(2, bVar);
                            }
                        }
                    } else {
                        a(1024, bVar);
                    }
                } else {
                    a(512, bVar);
                }
            } else {
                a(256, bVar);
            }
        } else {
            a(1, bVar);
        }
    }
}
