package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0J48, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0J48 extends C0J1U {
    @Override // X.C0J1U, com.tt.miniapp.container.BaseContainerActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.int4.pla20.InteractBaseHostProcessActivity", "com_bytedance_bdp_app_interactgame_placeholder_InteractBaseHostProcessActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
