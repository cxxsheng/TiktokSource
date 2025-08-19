package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0J4B, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0J4B extends ActivityC489520J1n {
    @Override // X.ActivityC489520J1n
    public final boolean isInHostStack() {
        return true;
    }

    @Override // X.ActivityC489520J1n, X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.min1.pla20.MiniGameFloatStyleHostStackActivity", "com_minigame_merge_miniapphost_placeholder_MiniGameFloatStyleHostStackActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
