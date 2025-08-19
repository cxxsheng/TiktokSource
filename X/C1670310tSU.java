package X;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.pinch.bgplay.service.PinchBgPlayService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tSU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1670310tSU {
    public final InterfaceC1659530tB6 LIZ;
    public final FeedParam LIZIZ;
    public BinderC1668260tPB LIZJ;
    public final ServiceConnectionC1670300tST LIZLLL;
    public boolean LJ;

    public final void LIZJ() {
        C2201491AzA c2201491AzA;
        BinderC1668260tPB binderC1668260tPB = this.LIZJ;
        if (binderC1668260tPB != null) {
            PinchBgPlayService pinchBgPlayService = binderC1668260tPB.a;
            if (pinchBgPlayService.e) {
                pinchBgPlayService.e = false;
                pinchBgPlayService.stopForeground(true);
                if (Build.VERSION.SDK_INT >= 33 && (c2201491AzA = pinchBgPlayService.c) != null) {
                    c2201491AzA.LJFF.cancel(R.id.td0);
                }
            }
        }
    }

    public final void LIZ() {
        try {
            ALog.v("PinchBgPlayServiceC", "binding service");
            Intent intent = new Intent(this.LIZ.getContextP(), (Class<?>) PinchBgPlayService.class);
            if (Build.VERSION.SDK_INT >= 34) {
                Context contextP = this.LIZ.getContextP();
                if (contextP != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(contextP, intent, this.LIZLLL, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID);
                }
            } else {
                Context contextP2 = this.LIZ.getContextP();
                if (contextP2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(contextP2, intent, this.LIZLLL, 1);
                }
            }
            this.LJ = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pin.bgp.se.pin6", "biser", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("PinchBgPlayServiceC", "error binding service", th);
        }
    }

    public final void LIZIZ() {
        PinchBgPlayService pinchBgPlayService;
        C2201491AzA c2201491AzA;
        BinderC1668260tPB binderC1668260tPB = this.LIZJ;
        if (binderC1668260tPB != null && (c2201491AzA = (pinchBgPlayService = binderC1668260tPB.a).c) != null) {
            pinchBgPlayService.e = true;
            if (!c2201491AzA.LJI) {
                Notification notificationLIZ = c2201491AzA.LIZ();
                c2201491AzA.LIZJ = notificationLIZ;
                try {
                    if (Build.VERSION.SDK_INT >= 34) {
                        if (notificationLIZ != null) {
                            c2201491AzA.LIZ.startForeground(R.id.td0, notificationLIZ, 2);
                            return;
                        }
                        return;
                    }
                    c2201491AzA.LIZ.startForeground(R.id.td0, notificationLIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pin.bgp.se.no.not13", "sfor3ser", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.e("NotificationController", "创建前台服务异常", th);
                }
            }
        }
    }

    public final void LIZLLL() {
        try {
            ALog.v("PinchBgPlayServiceC", "unbinding service");
            LIZJ();
            Context contextP = this.LIZ.getContextP();
            if (contextP != null) {
                contextP.unbindService(this.LIZLLL);
            }
            Context contextP2 = this.LIZ.getContextP();
            if (contextP2 != null) {
                contextP2.stopService(new Intent(this.LIZ.getContextP(), (Class<?>) PinchBgPlayService.class));
            }
            this.LJ = false;
            C1664560tJD.LIZ.LJ = null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pin.bgp.se.pin6", "unbser", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("PinchBgPlayServiceC", "error unbinding service", th);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0tST] */
    public C1670310tSU(InterfaceC1659530tB6 feedContext, FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.LIZ = feedContext;
        this.LIZIZ = feedParam;
        this.LIZLLL = new ServiceConnection() { // from class: X.0tST
            public AsyncContext _async_context;

            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(iBinder);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
            }

            public final void LIZ(IBinder iBinder) {
                BinderC1668260tPB binderC1668260tPB;
                BinderC1668260tPB binderC1668260tPB2;
                C1670310tSU c1670310tSU = this.a;
                if (iBinder instanceof BinderC1668260tPB) {
                    binderC1668260tPB = (BinderC1668260tPB) iBinder;
                } else {
                    binderC1668260tPB = null;
                }
                c1670310tSU.LIZJ = binderC1668260tPB;
                InterfaceC1659530tB6 feedContext2 = c1670310tSU.LIZ;
                Intrinsics.checkNotNullParameter(feedContext2, "feedContext");
                BinderC1668260tPB binderC1668260tPB3 = c1670310tSU.LIZJ;
                if (binderC1668260tPB3 != null) {
                    binderC1668260tPB3.LIZ(feedContext2);
                }
                this.a.LIZIZ();
                C1670310tSU c1670310tSU2 = this.a;
                FeedParam feedParam2 = c1670310tSU2.LIZIZ;
                if (feedParam2 != null && feedParam2.getAccountType() != null && (binderC1668260tPB2 = c1670310tSU2.LIZJ) != null) {
                    PinchBgPlayService pinchBgPlayService = binderC1668260tPB2.a;
                    pinchBgPlayService.getClass();
                    C2201491AzA c2201491AzA = pinchBgPlayService.c;
                }
                C1664560tJD.LIZ.LJ = this.a.LIZJ;
            }
        };
    }
}
