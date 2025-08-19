package X;

import android.app.servertransaction.ClientTransaction;
import android.app.servertransaction.ClientTransactionItem;
import android.app.servertransaction.LaunchActivityItem;
import android.app.servertransaction.ResumeActivityItem;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Observable;
import java.util.Observer;

/* renamed from: X.0HVc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446250HVc extends AbstractC447610Ha8 implements Handler.Callback, Observer {
    public static volatile C446250HVc h;
    public int a;
    public final WeakHandler b;
    public long c;
    public long d;
    public String e;
    public boolean f;
    public boolean g;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZJ(message);
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public C446250HVc() {
        C440770HAa c440770HAaLIZJ = C440770HAa.LIZJ();
        c440770HAaLIZJ.LIZ(this);
        this.b = c440770HAaLIZJ.a;
    }

    public final String LJ(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            return component.toShortString();
        }
        return intent.getAction();
    }

    public final void LJII(Message message) {
        Object obj = message.obj;
        try {
            if (message.what == 113) {
                Field declaredField = obj.getClass().getDeclaredField("intent");
                declaredField.setAccessible(true);
                Intent intent = (Intent) declaredField.get(obj);
                C0HZA.LIZIZ("ProcessStartMonitor", "[processReceiver]intent:" + intent);
                LIZLLL(2, LJ(intent));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.mon.ProcessStartMonitor", "prrec4", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("ProcessStartMonitor", "error when processReceiver", th);
        }
    }

    public final void LIZJ(Message message) {
        boolean z;
        switch (message.what) {
            case 4141031:
                C0HZA.LIZIZ("ProcessStartMonitor", "on MSG_WHAT_DETECT_START_COMPONENT_TIME_OUT");
                if (C0HBG.LIZ().g > 0) {
                    z = true;
                } else {
                    z = false;
                }
                LJFF(PushServiceManager.get().getIRedBadgeExternalService().getBadgeNumberWhenAppLaunch(C0HAY.LIZ), 0L, true, 0L, z);
                break;
            case 4141032:
                C0HZA.LIZIZ("ProcessStartMonitor", "on MSG_WHAT_TO_FOREGROUND_TIME_OUT");
                long j = C0HBG.LIZ().g;
                int badgeNumberWhenAppLaunch = PushServiceManager.get().getIRedBadgeExternalService().getBadgeNumberWhenAppLaunch(C0HAY.LIZ);
                if (j > 0) {
                    long j2 = j - this.c;
                    long j3 = j - this.d;
                    C0HZA.LIZIZ("ProcessStartMonitor", String.format("on MSG_WHAT_TO_FOREGROUND_TIME_OUT:app success to foreground,processLaunchToForegroundTimeCost is %s,mLaunchComponent is %s,componentStartToForegroundTimeCost is %s, badgeNumberWhenAppLaunch is %s", Long.valueOf(j2), this.e, Long.valueOf(j3), Integer.valueOf(badgeNumberWhenAppLaunch)));
                    LJFF(badgeNumberWhenAppLaunch, j2, false, j3, true);
                    break;
                } else {
                    C0HZA.LIZIZ("ProcessStartMonitor", "on MSG_WHAT_TO_FOREGROUND_TIME_OUT:app failed to foreground");
                    LJFF(badgeNumberWhenAppLaunch, 0L, false, 0L, false);
                    break;
                }
        }
    }

    public final void LJI(Message message) {
        Object obj = message.obj;
        try {
            int i = message.what;
            if (i == 100) {
                Field declaredField = obj.getClass().getDeclaredField("intent");
                declaredField.setAccessible(true);
                Intent intent = (Intent) declaredField.get(obj);
                C0HZA.LIZIZ("ProcessStartMonitor", "[processActivity]intent:" + intent);
                LIZLLL(3, LJ(intent));
                return;
            }
            if (i == 159 && (obj instanceof ClientTransaction) && (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJ(ClientTransaction.class, "getLifecycleStateRequest", new Class[0]), obj, new Object[0]) instanceof ResumeActivityItem)) {
                Method declaredMethod = ClientTransaction.class.getDeclaredMethod("getCallbacks", new Class[0]);
                declaredMethod.setAccessible(true);
                for (ClientTransactionItem clientTransactionItem : (List) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, obj, new Object[0])) {
                    if (TextUtils.equals(clientTransactionItem.getClass().getCanonicalName(), LaunchActivityItem.class.getCanonicalName())) {
                        Field fieldLIZLLL = C02ZK.LIZLLL(LaunchActivityItem.class, "mIntent");
                        Field fieldLIZLLL2 = C02ZK.LIZLLL(LaunchActivityItem.class, "mInfo");
                        fieldLIZLLL.setAccessible(true);
                        fieldLIZLLL2.setAccessible(true);
                        Intent intent2 = (Intent) fieldLIZLLL.get(clientTransactionItem);
                        intent2.setExtrasClassLoader(C446250HVc.class.getClassLoader());
                        C0HZA.LIZIZ("ProcessStartMonitor", "[processActivity]intent:" + intent2);
                        LIZLLL(3, LJ(intent2));
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.mon.ProcessStartMonitor", "prac", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("ProcessStartMonitor", "error when processActivity ", th);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void LJIIIIZZ(Message message) {
        try {
            Object obj = message.obj;
            int i = message.what;
            if (i == 114) {
                Field declaredField = obj.getClass().getDeclaredField("info");
                declaredField.setAccessible(true);
                ServiceInfo serviceInfo = (ServiceInfo) declaredField.get(obj);
                C0HZA.LIZIZ("ProcessStartMonitor", "[processService]ServiceInfo:" + serviceInfo);
                LIZLLL(1, serviceInfo.name);
                return;
            }
            if (i == 115) {
                Field declaredField2 = obj.getClass().getDeclaredField("args");
                declaredField2.setAccessible(true);
                Intent intent = (Intent) declaredField2.get(obj);
                C0HZA.LIZIZ("ProcessStartMonitor", "[processService]intent:" + intent);
                LIZLLL(1, LJ(intent));
                return;
            }
            if (i == 121) {
                Field declaredField3 = obj.getClass().getDeclaredField("intent");
                declaredField3.setAccessible(true);
                Intent intent2 = (Intent) declaredField3.get(obj);
                C0HZA.LIZIZ("ProcessStartMonitor", "[processService]intent:" + intent2);
                LIZLLL(1, LJ(intent2));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.mon.ProcessStartMonitor", "prser", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("ProcessStartMonitor", "error when processService", th);
        }
    }

    public final void LIZLLL(int i, String str) {
        if (!this.f) {
            this.f = true;
            C0HZA.LIZIZ("ProcessStartMonitor", String.format("[finishedDetect] startType is %s startComponent is %s", Integer.valueOf(i), str));
            this.a = i;
            this.e = str;
            this.d = System.currentTimeMillis();
            QmiHandler.removeMessages2(this.b, 4141031);
            this.b.sendEmptyMessageDelayed(4141032, 5000L);
        }
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[update]isInBackGround:");
        sb.append(zBooleanValue);
        C0HZA.LIZIZ("ProcessStartMonitor", StringBuilderCache.release(sb));
        if (!zBooleanValue) {
            if (this.a != 0) {
                this.b.sendEmptyMessage(4141032);
            }
            C0HBG.LIZ().deleteObserver(this);
        }
    }

    @Override // X.AbstractC447610Ha8
    public final C447650HaC LIZIZ(Object obj, Method method, Object[] objArr) {
        try {
            if (!this.f && TextUtils.equals(method.getName(), "handleMessage")) {
                Message message = (Message) objArr[0];
                int i = message.what;
                if (i != 100) {
                    if (i != 121) {
                        if (i != 159) {
                            switch (i) {
                                case 113:
                                    C0HZA.LIZIZ("ProcessStartMonitor", "handleMessage:RECEIVER");
                                    LJII(message);
                                    break;
                                case 114:
                                    C0HZA.LIZIZ("ProcessStartMonitor", "handleMessage:CREATE_SERVICE");
                                    LJIIIIZZ(message);
                                    break;
                                case 115:
                                    C0HZA.LIZIZ("ProcessStartMonitor", "handleMessage:SERVICE_ARGS");
                                    LJIIIIZZ(message);
                                    break;
                                default:
                                    C0HZA.LIZIZ("ProcessStartMonitor", String.format("handleMessage:%s", Integer.valueOf(i)));
                                    break;
                            }
                        } else {
                            C0HZA.LIZIZ("ProcessStartMonitor", "handleMessage:EXECUTE_TRANSACTION");
                            try {
                                Method methodLJIIIIZZ = C02ZK.LJIIIIZZ(ClientTransaction.class, "getLifecycleStateRequest", new Class[0]);
                                methodLJIIIIZZ.setAccessible(true);
                                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLJIIIIZZ, message.obj, new Object[0]) instanceof ResumeActivityItem) {
                                    C0HZA.LIZIZ("ProcessStartMonitor", "handleMessage:EXECUTE_TRANSACTION-->LAUNCH_ACTIVITY");
                                    LJI(message);
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.pus.mon.ProcessStartMonitor", "pro3metinv1", "java/lang/Throwable", ProfileManager.VERSION);
                                C0HZA.LJFF("ProcessStartMonitor", "handleMessage:error when parse EXECUTE_TRANSACTION", th);
                            }
                        }
                    } else {
                        C0HZA.LIZIZ("ProcessStartMonitor", "handleMessage:BIND_SERVICE");
                        LJIIIIZZ(message);
                    }
                } else {
                    C0HZA.LIZIZ("ProcessStartMonitor", "handleMessage:LAUNCH_ACTIVITY");
                    LJI(message);
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.pus.mon.ProcessStartMonitor", "pro3metinv1", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("ProcessStartMonitor", "error when handleMessage ", th2);
        }
        return new C447650HaC();
    }

    public final void LJFF(int i, long j, boolean z, long j2, boolean z2) {
        boolean zCurProcessIsFirstProcess = PushServiceManager.get().getAliveMonitorService().curProcessIsFirstProcess(C0HAY.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLaunchEvent,mHasReportLaunch is ");
        sb.append(this.g);
        sb.append(" successToForeGround:");
        sb.append(z2);
        sb.append(" mStartType:");
        sb.append(this.a);
        sb.append(" mLaunchComponent:");
        sb.append(this.e);
        sb.append(" curProcessIsFirstProcess:");
        sb.append(zCurProcessIsFirstProcess);
        C0HZA.LIZIZ("ProcessStartMonitor", StringBuilderCache.release(sb));
        if (this.g) {
            return;
        }
        this.g = true;
        C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
        c0hz3.LJIILIIL().onLaunchEvent(z, z2, j, j2, i, this.a, this.e);
        c0hz3.LJIILIIL().onProcessStartEvent(z, z2, j, j2, i, this.a, this.e, zCurProcessIsFirstProcess);
        if (!z2 && zCurProcessIsFirstProcess) {
            PushServiceManager.get().getIAllianceService().onBackgroundProcessAlive(this.e);
        }
    }
}
