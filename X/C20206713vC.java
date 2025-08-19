package X;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.listen.service.ListenAwemeAudioService;
import com.ss.android.ugc.aweme.listen.service.MediaSessionController;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13vC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20206713vC {
    public final FragmentActivity LIZ;
    public final ListenAwemeNewPlayer LIZIZ;
    public boolean LIZJ;
    public BinderC20194313tC LIZLLL;
    public final C20206613vB LJ;
    public final ServiceConnectionC20194113tA LJFF;

    public final void LIZIZ() {
        BinderC20194313tC binderC20194313tC;
        if (this.LIZJ && (binderC20194313tC = this.LIZLLL) != null) {
            LIZJ();
            C20206613vB handler = this.LJ;
            Intrinsics.checkNotNullParameter(handler, "handler");
            ListenAwemeAudioService listenAwemeAudioService = binderC20194313tC.a;
            listenAwemeAudioService.h = handler;
            ListenAwemeNewPlayer listenAwemeNewPlayer = this.LIZIZ;
            listenAwemeAudioService.a = listenAwemeNewPlayer;
            MediaSessionController mediaSessionController = listenAwemeAudioService.c;
            if (mediaSessionController != null) {
                mediaSessionController.LIZJ(listenAwemeNewPlayer);
            }
            C2201471Az8 c2201471Az8 = listenAwemeAudioService.d;
            if (c2201471Az8 != null) {
                ListenAwemeNewPlayer listenAwemeNewPlayer2 = listenAwemeAudioService.a;
                ListenAwemeNewPlayer listenAwemeNewPlayer3 = c2201471Az8.LIZJ;
                if (listenAwemeNewPlayer3 != null) {
                    listenAwemeNewPlayer3.LJIIJ(c2201471Az8.LJIIIIZZ);
                }
                c2201471Az8.LIZJ = listenAwemeNewPlayer2;
                if (listenAwemeNewPlayer2 != null) {
                    listenAwemeNewPlayer2.LIZ(c2201471Az8.LJIIIIZZ);
                }
            }
            ListenAwemeNewPlayer listenAwemeNewPlayer4 = listenAwemeAudioService.a;
            if (listenAwemeNewPlayer4 != null) {
                listenAwemeNewPlayer4.LIZ(listenAwemeAudioService.f);
            }
        }
    }

    public final void LIZJ() {
        BinderC20194313tC binderC20194313tC = this.LIZLLL;
        if (binderC20194313tC != null) {
            ListenAwemeAudioService listenAwemeAudioService = binderC20194313tC.a;
            listenAwemeAudioService.getClass();
            C20210613vp.LIZ(null, "BackgroundAudioService showForeground");
            C2201471Az8 c2201471Az8 = listenAwemeAudioService.d;
            if (c2201471Az8 != null) {
                listenAwemeAudioService.e = true;
                Notification notificationLIZ = c2201471Az8.LIZ();
                c2201471Az8.LJFF = notificationLIZ;
                try {
                    if (Build.VERSION.SDK_INT >= 34) {
                        if (notificationLIZ != null) {
                            ListenAwemeAudioService listenAwemeAudioService2 = c2201471Az8.LIZ;
                            c2201471Az8.LJ.getClass();
                            listenAwemeAudioService2.startForeground(R.id.oy5, notificationLIZ, 2);
                            return;
                        }
                        return;
                    }
                    ListenAwemeAudioService listenAwemeAudioService3 = c2201471Az8.LIZ;
                    c2201471Az8.LJ.getClass();
                    listenAwemeAudioService3.startForeground(R.id.oy5, c2201471Az8.LJFF);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lis1.se.no.not13", "sfor3ser", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.e("NotificationController2", "创建前台服务异常", th);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.13vB] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.13tA] */
    public C20206713vC(FragmentActivity activity, ListenAwemeNewPlayer player) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(player, "player");
        this.LIZ = activity;
        this.LIZIZ = player;
        this.LJ = new InterfaceC20206813vD() { // from class: X.13vB
            @Override // X.InterfaceC20206813vD
            public final void LIZ() {
                if (!this.LIZ.LIZ.isFinishing()) {
                    this.LIZ.LIZ.finish();
                }
            }
        };
        this.LJFF = new ServiceConnection() { // from class: X.13tA
            public AsyncContext _async_context;

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
                this.a.LIZJ = false;
                ALog.e("ListenAwemeServiceC", "service disconnected");
            }

            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                BinderC20194313tC binderC20194313tC;
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    C20206713vC c20206713vC = this.a;
                    c20206713vC.LIZJ = true;
                    if (iBinder instanceof BinderC20194313tC) {
                        binderC20194313tC = (BinderC20194313tC) iBinder;
                    } else {
                        binderC20194313tC = ListenAwemeAudioService.i;
                    }
                    c20206713vC.LIZLLL = binderC20194313tC;
                    c20206713vC.LIZIZ();
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
    }

    public static void LIZ(FragmentActivity fragmentActivity, Intent intent, ServiceConnectionC20194113tA serviceConnectionC20194113tA, int i) {
        if (serviceConnectionC20194113tA != null) {
            CallbackContextCarrier.captureAndSet(serviceConnectionC20194113tA);
        }
        if (!HeliosOptimize.shouldSkip(101401, fragmentActivity)) {
            Object[] objArr = {intent, serviceConnectionC20194113tA, Integer.valueOf(i)};
            if (!HeliosOptimize.shouldSkip(101401, fragmentActivity, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z");
                extraInfo.setHashTokenValue(1626919785);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(101401, "androidx/fragment/app/FragmentActivity", "bindService", fragmentActivity, objArr, "boolean", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                    return;
                }
            }
        }
        fragmentActivity.bindService(intent, serviceConnectionC20194113tA, i);
    }
}
