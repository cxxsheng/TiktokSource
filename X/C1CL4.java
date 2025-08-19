package X;

import android.view.View;
import androidx.appcompat.app.AppCompatDelegateImpl;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1CL4, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CL4 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AppCompatDelegateImpl a;

    @Override // java.lang.Runnable
    public final void run() {
        AppCompatDelegateImpl appCompatDelegateImpl = this.a;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(appCompatDelegateImpl.mActionModePopup, appCompatDelegateImpl.mActionModeView, 55, 0, 0);
        this.a.endOnGoingFadeAnimation();
        if (this.a.shouldAnimateActionModeView()) {
            this.a.mActionModeView.setAlpha(0.0f);
            AppCompatDelegateImpl appCompatDelegateImpl2 = this.a;
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate = ViewCompat.animate(appCompatDelegateImpl2.mActionModeView);
            viewPropertyAnimatorCompatAnimate.alpha(1.0f);
            appCompatDelegateImpl2.mFadeAnim = viewPropertyAnimatorCompatAnimate;
            this.a.mFadeAnim.setListener(new C2232731CKe() { // from class: X.1CL9
                @Override // X.C2232731CKe, X.InterfaceC2232881CKt
                public final void onAnimationStart() {
                    this.LIZ.a.mActionModeView.setVisibility(0);
                }

                @Override // X.InterfaceC2232881CKt
                public final void LIZ(View view) {
                    this.LIZ.a.mActionModeView.setAlpha(1.0f);
                    this.LIZ.a.mFadeAnim.setListener(null);
                    this.LIZ.a.mFadeAnim = null;
                }
            });
            return;
        }
        this.a.mActionModeView.setAlpha(1.0f);
        this.a.mActionModeView.setVisibility(0);
    }

    public C1CL4(AppCompatDelegateImpl appCompatDelegateImpl) {
        this.a = appCompatDelegateImpl;
    }
}
