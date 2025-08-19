package X;

import android.view.MenuItem;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.app.AppCompatCallback;
import androidx.appcompat.app.AppCompatDelegateImpl;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import com.GlobalProxyLancet;
import t.TimonTransmit;

/* renamed from: X.1CL1, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CL1 implements InterfaceC2232761CKh {
    public final InterfaceC2232761CKh LIZ;
    public final /* synthetic */ AppCompatDelegateImpl LIZIZ;

    @Override // X.InterfaceC2232761CKh
    public final void LIZIZ(AbstractC2232801CKl abstractC2232801CKl) {
        this.LIZ.LIZIZ(abstractC2232801CKl);
        AppCompatDelegateImpl appCompatDelegateImpl = this.LIZIZ;
        if (appCompatDelegateImpl.mActionModePopup != null) {
            TimonTransmit.android_view_View_removeCallbacks(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(appCompatDelegateImpl.mWindow), this.LIZIZ.mShowActionModePopup);
        }
        AppCompatDelegateImpl appCompatDelegateImpl2 = this.LIZIZ;
        if (appCompatDelegateImpl2.mActionModeView != null) {
            appCompatDelegateImpl2.endOnGoingFadeAnimation();
            AppCompatDelegateImpl appCompatDelegateImpl3 = this.LIZIZ;
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate = ViewCompat.animate(appCompatDelegateImpl3.mActionModeView);
            viewPropertyAnimatorCompatAnimate.alpha(0.0f);
            appCompatDelegateImpl3.mFadeAnim = viewPropertyAnimatorCompatAnimate;
            this.LIZIZ.mFadeAnim.setListener(new C2232731CKe() { // from class: X.1CL3
                @Override // X.InterfaceC2232881CKt
                public final void LIZ(View view) {
                    this.LIZ.LIZIZ.mActionModeView.setVisibility(8);
                    AppCompatDelegateImpl appCompatDelegateImpl4 = this.LIZ.LIZIZ;
                    PopupWindow popupWindow = appCompatDelegateImpl4.mActionModePopup;
                    if (popupWindow != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                    } else if (appCompatDelegateImpl4.mActionModeView.getParent() instanceof View) {
                        ViewCompat.requestApplyInsets((View) this.LIZ.LIZIZ.mActionModeView.getParent());
                    }
                    this.LIZ.LIZIZ.mActionModeView.LJII();
                    this.LIZ.LIZIZ.mFadeAnim.setListener(null);
                    AppCompatDelegateImpl appCompatDelegateImpl5 = this.LIZ.LIZIZ;
                    appCompatDelegateImpl5.mFadeAnim = null;
                    ViewCompat.requestApplyInsets(appCompatDelegateImpl5.mSubDecor);
                }
            });
        }
        AppCompatDelegateImpl appCompatDelegateImpl4 = this.LIZIZ;
        AppCompatCallback appCompatCallback = appCompatDelegateImpl4.mAppCompatCallback;
        if (appCompatCallback != null) {
            appCompatCallback.onSupportActionModeFinished(appCompatDelegateImpl4.mActionMode);
        }
        AppCompatDelegateImpl appCompatDelegateImpl5 = this.LIZIZ;
        appCompatDelegateImpl5.mActionMode = null;
        ViewCompat.requestApplyInsets(appCompatDelegateImpl5.mSubDecor);
    }

    public C1CL1(AppCompatDelegateImpl appCompatDelegateImpl, InterfaceC2232761CKh interfaceC2232761CKh) {
        this.LIZIZ = appCompatDelegateImpl;
        this.LIZ = interfaceC2232761CKh;
    }

    @Override // X.InterfaceC2232761CKh
    public final boolean LIZ(AbstractC2232801CKl abstractC2232801CKl, MenuItem menuItem) {
        return this.LIZ.LIZ(abstractC2232801CKl, menuItem);
    }

    @Override // X.InterfaceC2232761CKh
    public final boolean LIZLLL(AbstractC2232801CKl abstractC2232801CKl, C1CJJ c1cjj) {
        return this.LIZ.LIZLLL(abstractC2232801CKl, c1cjj);
    }

    @Override // X.InterfaceC2232761CKh
    public final boolean LIZJ(AbstractC2232801CKl abstractC2232801CKl, C1CJJ c1cjj) {
        ViewCompat.requestApplyInsets(this.LIZIZ.mSubDecor);
        return this.LIZ.LIZJ(abstractC2232801CKl, c1cjj);
    }
}
