package X;

import O.O;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19QU, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19QU {
    public C0L19 LIZ;
    public HandlerC285110Azi LIZIZ;

    public final void LIZ() {
        try {
            HandlerC285110Azi handlerC285110Azi = this.LIZIZ;
            if (handlerC285110Azi != null) {
                handlerC285110Azi.postDelayed(new Runnable() { // from class: X.19QV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0L19 c0l19 = this.a.LIZ;
                        if (c0l19 != null) {
                            c0l19.LIZJ();
                        }
                        HandlerC285110Azi handlerC285110Azi2 = this.a.LIZIZ;
                        if (handlerC285110Azi2 != null) {
                            QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi2, null);
                        }
                        C19QU c19qu = this.a;
                        c19qu.LIZ = null;
                        c19qu.LIZIZ = null;
                    }
                }, 500L);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.use28", "dispop", "java/lang/Throwable", ProfileManager.VERSION);
            C1G59.LJI(C530450KkS.LIZIZ, O.C("dismiss permission pop error:", Log.getStackTraceString(th)));
        }
    }

    public final void LIZIZ(FragmentActivity fragmentActivity, final String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        if (fragmentActivity == null) {
            return;
        }
        try {
            if (this.LIZ == null) {
                this.LIZ = ComplianceServiceProvider.businessService().createRequestPermissionPopup(fragmentActivity);
            }
            if (this.LIZIZ == null) {
                HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(fragmentActivity);
                QmiHandler.setName2(handlerC285110Azi, "UserPersonPrivacyProtectHelper_showPermissionPopup_safeHandler");
                this.LIZIZ = handlerC285110Azi;
            }
            HandlerC285110Azi handlerC285110Azi2 = this.LIZIZ;
            if (handlerC285110Azi2 != null) {
                handlerC285110Azi2.postDelayed(new Runnable() { // from class: X.19QT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0L19 c0l19;
                        if (CreativePermissionManager.LJIILLIIL(SetsKt__SetsJVMKt.setOf(permission))) {
                            C0L19 c0l192 = this.LIZ;
                            if (c0l192 != null) {
                                c0l192.LJII();
                                return;
                            }
                            return;
                        }
                        if (Intrinsics.areEqual(permission, "android.permission.CAMERA")) {
                            C0L19 c0l193 = this.LIZ;
                            if (c0l193 == null) {
                                return;
                            }
                            c0l193.LJIILLIIL();
                            return;
                        }
                        if (!Intrinsics.areEqual(permission, "android.permission.RECORD_AUDIO") || (c0l19 = this.LIZ) == null) {
                            return;
                        }
                        c0l19.LJIIIIZZ();
                    }
                }, 100L);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.use28", "spepop", "java/lang/Throwable", ProfileManager.VERSION);
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show permission pop error:");
            sb.append(Log.getStackTraceString(th));
            C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
        }
    }
}
