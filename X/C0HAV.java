package X;

import android.os.Handler;
import android.os.Message;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.push.interfaze.IEventReportListener;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: X.0HAV, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HAV implements C0HAZ, Handler.Callback, Observer {
    public final C0HAX a;
    public final Set<Integer> b = new HashSet();
    public final Map<Integer, C0HAW> c = new HashMap();
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final C439580H5l e = new IEventReportListener.IEventReportCallback() { // from class: X.0H5l
        @Override // com.bytedance.common.push.interfaze.IEventReportListener.IEventReportCallback
        public final List<String> needMonitorEventList() {
            return this.LIZ.a.LJII;
        }

        @Override // com.bytedance.common.push.interfaze.IEventReportListener.IEventReportCallback
        public void onEvent(String str, JSONObject jSONObject) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onEvent]eventName:");
            sb.append(str);
            C0HZA.LJI("TokenRetryService", StringBuilderCache.release(sb));
            if (this.LIZ.a.LJII.contains(str)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[onEvent]retry token register because event:");
                sb2.append(str);
                C0HZA.LJI("TokenRetryService", StringBuilderCache.release(sb2));
                synchronized (this.LIZ.c) {
                    if (((HashMap) this.LIZ.c).isEmpty()) {
                        C0HZA.LJI("TokenRetryService", "[onEvent]unregister eventReportListener because  mTokenRetryTaskMap is empty");
                    } else {
                        synchronized (this.LIZ.c) {
                            for (C0HAW c0haw : ((HashMap) this.LIZ.c).values()) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("event_trigger-");
                                sb3.append(str);
                                c0haw.LIZIZ(StringBuilderCache.release(sb3));
                            }
                        }
                    }
                }
            }
        }
    };
    public int f = 0;
    public boolean g = false;
    public boolean h = false;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LIZ(message);
        } finally {
            StackCarrier.restore();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0H5l] */
    public C0HAV() {
        C0HZB.LIZIZ().getClass();
        this.a = C0HZB.LIZLLL().LJJLIIIJL();
        C440770HAa.LIZJ().LIZ(this);
    }

    public final void LIZIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onPushAdapterRegister]pushType:");
        sb.append(i);
        C0HZA.LJI("TokenRetryService", StringBuilderCache.release(sb));
        C0HAX c0hax = this.a;
        if (!c0hax.LIZ) {
            C0HZA.LJI("TokenRetryService", "[onPushAdapterRegister]do nothing because enableTokenRetry is false");
            return;
        }
        if (!c0hax.LIZJ.contains(Integer.valueOf(i))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[onPushAdapterRegister]do nothing because needRetryChannel not contains ");
            sb2.append(i);
            C0HZA.LJI("TokenRetryService", StringBuilderCache.release(sb2));
            return;
        }
        synchronized (this.b) {
            if (((HashSet) this.b).contains(Integer.valueOf(i))) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[onPushAdapterRegister]do nothing because mNeedRetrySenderSet has contains ");
                sb3.append(i);
                C0HZA.LJI("TokenRetryService", StringBuilderCache.release(sb3));
                return;
            }
            ((HashSet) this.b).add(Integer.valueOf(i));
            long j = this.a.LIZIZ * 1000;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[onPushAdapterRegister]send token register timeout message after ");
            sb4.append(j);
            C0HZA.LJI("TokenRetryService", StringBuilderCache.release(sb4));
            WeakHandler weakHandler = C440770HAa.LIZJ().a;
            weakHandler.sendMessageDelayed(weakHandler.obtainMessage(20250115, Integer.valueOf(i)), j);
        }
    }

    public final void LIZJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onUpdateTokenSuccess]pushType:");
        sb.append(i);
        C0HZA.LJI("TokenRetryService", StringBuilderCache.release(sb));
        if (!this.a.LIZ) {
            C0HZA.LJI("TokenRetryService", "[onUpdateTokenSuccess]do nothing because enableTokenRetry is false");
            return;
        }
        synchronized (this.b) {
            if (!((HashSet) this.b).contains(Integer.valueOf(i))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[onUpdateTokenSuccess]needn't retry:");
                sb2.append(i);
                C0HZA.LJI("TokenRetryService", StringBuilderCache.release(sb2));
                return;
            }
            ((HashSet) this.b).remove(Integer.valueOf(i));
            synchronized (this.c) {
                if (!((HashMap) this.c).isEmpty()) {
                    C0HAW c0haw = (C0HAW) ((HashMap) this.c).get(Integer.valueOf(i));
                    if (c0haw != null) {
                        C0HZ3.LJIJJLI.LJIILIIL().onTokenRetryResult(i, true, c0haw.LIZIZ);
                        ((HashMap) this.c).remove(Integer.valueOf(i));
                    }
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[onUpdateTokenSuccess]remove timeout message for ");
            sb3.append(i);
            C0HZA.LJI("TokenRetryService", StringBuilderCache.release(sb3));
            QmiHandler.removeMessages2(C440770HAa.LIZJ().a, 20250115, Integer.valueOf(i));
        }
    }

    public final boolean LIZ(Message message) {
        int i = message.what;
        if (i == 20250115) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[handleMessage]MSG_WHAT_TOKEN_REGISTER_TIMEOUT:");
            sb.append(message.obj);
            C0HZA.LJI("TokenRetryService", StringBuilderCache.release(sb));
            LIZLLL(((Integer) message.obj).intValue());
            return true;
        }
        if (i == 20250117) {
            C0HZA.LJI("TokenRetryService", "[handleMessage]MSG_WHAT_TOKEN_REGISTER_AGAIN");
            synchronized (this.c) {
                if (!((HashMap) this.c).isEmpty()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[handleMessage]maxLoopRetryTimes:");
                    sb2.append(this.a.LJ);
                    sb2.append(" mLoopRetryTimes:");
                    sb2.append(this.f);
                    C0HZA.LJI("TokenRetryService", StringBuilderCache.release(sb2));
                    int i2 = this.a.LJ;
                    if (i2 > 0 && this.f >= i2) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[handleMessage]not loop retry because mLoopRetryTimes >maxRetryTimes,mLoopRetryTimes:");
                        sb3.append(this.f);
                        sb3.append(" maxRetryTimes:");
                        sb3.append(this.a.LJ);
                        C0HZA.LJI("TokenRetryService", StringBuilderCache.release(sb3));
                        return true;
                    }
                    this.f++;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[handleMessage]update mLoopRetryTimes to ");
                    sb4.append(this.f);
                    C0HZA.LJI("TokenRetryService", StringBuilderCache.release(sb4));
                    Iterator it = ((HashMap) this.c).values().iterator();
                    while (it.hasNext()) {
                        ((C0HAW) it.next()).LIZIZ("interval_loop");
                    }
                    WeakHandler weakHandler = C440770HAa.LIZJ().a;
                    weakHandler.sendMessageDelayed(weakHandler.obtainMessage(20250117), this.a.LJFF * 1000);
                } else {
                    this.f = 0;
                    C0HZA.LJI("TokenRetryService", "[handleMessage]update mLoopRetryTimes to 0");
                }
                return true;
            }
        }
        if (i != 20250116) {
            return false;
        }
        int iIntValue = ((Integer) message.obj).intValue();
        String string = message.getData().getString("retry_reason");
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("[handleMessage]MSG_WHAT_TOKEN_RETRY_TIMEOUT:");
        sb5.append(message.obj);
        sb5.append(" retryReason:");
        sb5.append(string);
        C0HZA.LJI("TokenRetryService", StringBuilderCache.release(sb5));
        synchronized (this.c) {
            if (!((HashMap) this.c).isEmpty()) {
                C0HAW c0haw = (C0HAW) ((HashMap) this.c).get(Integer.valueOf(iIntValue));
                if (c0haw != null) {
                    c0haw.LIZ(string);
                } else {
                    C0HZ3.LJIJJLI.LJIILIIL().onTokenRetryResult(iIntValue, true, string);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v48, types: [X.0H5k] */
    public final void LIZLLL(int i) {
        synchronized (this.c) {
            if (((C0HAW) ((HashMap) this.c).get(Integer.valueOf(i))) == null) {
                C0HAW c0haw = new C0HAW(this, i);
                ((HashMap) this.c).put(Integer.valueOf(i), c0haw);
            }
        }
        if (this.d.compareAndSet(false, true)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[registerTokenRetryCallback]retryAfterNetworkChanged:");
            sb.append(this.a.LIZLLL);
            sb.append(" loopRetryIntervalInSecond:");
            sb.append(this.a.LJFF);
            sb.append(" triggerRetryEventList.size:");
            sb.append(this.a.LJII.size());
            sb.append(" retryAfterEnterBackground:");
            sb.append(this.a.LJI);
            C0HZA.LJI("TokenRetryService", StringBuilderCache.release(sb));
            if (this.a.LIZLLL) {
                C438570H1o.LIZJ().LIZ(new InterfaceC438580H1p() { // from class: X.0H5k
                    @Override // X.InterfaceC438580H1p
                    public final void LIZ(String str, String str2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[onAvailableNetworkTypeChanged]lastType:");
                        sb2.append(str);
                        sb2.append(" curType:");
                        sb2.append(str2);
                        C0HZA.LJI("TokenRetryService", StringBuilderCache.release(sb2));
                        synchronized (this.LIZ.c) {
                            if (((HashMap) this.LIZ.c).isEmpty()) {
                                C0HZA.LJI("TokenRetryService", "[onCapabilitiesChanged]unregister NetworkCallback because  mTokenRetryTaskMap is empty");
                                return;
                            }
                            for (C0HAW c0haw2 : ((HashMap) this.LIZ.c).values()) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("network_type_changed-");
                                sb3.append(str2);
                                c0haw2.LIZIZ(StringBuilderCache.release(sb3));
                            }
                        }
                    }
                });
            }
            if (this.a.LJFF > 0) {
                WeakHandler weakHandler = C440770HAa.LIZJ().a;
                weakHandler.sendMessageDelayed(weakHandler.obtainMessage(20250117), this.a.LJFF * 1000);
            }
            if (!this.a.LJII.isEmpty()) {
                IEventReportListener eventReportListener = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration.getEventReportListener();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[registerTokenRetryCallback]eventReportListener:");
                sb2.append(eventReportListener);
                C0HZA.LJI("TokenRetryService", StringBuilderCache.release(sb2));
                if (eventReportListener != null) {
                    eventReportListener.registerEventReportCallback(this.e);
                } else {
                    C0HZA.LJIIIZ("TokenRetryService", "[registerTokenRetryCallback]not monitor event report because eventReportListener is null");
                }
            }
            if (this.a.LJI) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[registerTokenRetryCallback]mHasRegisterAppStatusObserver:");
                sb3.append(this.h);
                C0HZA.LJI("TokenRetryService", StringBuilderCache.release(sb3));
                if (!this.h) {
                    this.h = true;
                    this.g = ActivityLifecycleObserver.getIns().isBackGround();
                    ActivityLifecycleObserver.getIns().addObserver(this);
                }
            }
        }
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("app status changed,mIsBackground:");
        sb.append(this.g);
        sb.append(" isBackground:");
        sb.append(zBooleanValue);
        C0HZA.LJI("TokenRetryService", StringBuilderCache.release(sb));
        if (!this.g && zBooleanValue) {
            synchronized (this.c) {
                Iterator it = ((HashMap) this.c).values().iterator();
                while (it.hasNext()) {
                    ((C0HAW) it.next()).LIZIZ("enter_background");
                }
            }
        }
        this.g = zBooleanValue;
    }
}
