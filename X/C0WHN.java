package X;

import android.os.Bundle;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.ICustomToast;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* renamed from: X.0WHN, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WHN extends AbsActivity implements ICustomToast {
    public C0WHL a;

    @Override // android.app.Activity
    public final void overridePendingTransition(int i, int i2) {
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void dismissCustomToast() {
        C0WHL c0whl = this.a;
        if (c0whl != null) {
            c0whl.LIZ();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        C0WHO.LIZ(this, 0);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C0WHL c0whl = this.a;
        if (c0whl != null) {
            c0whl.LJFF = false;
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C0WHL c0whl = this.a;
        if (c0whl != null && !c0whl.LJ && !c0whl.LJFF) {
            QmiHandler.removeCallbacks2(c0whl.LJII, c0whl.LJIIIIZZ);
            c0whl.LIZ();
            c0whl.LJ = true;
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        C0WHL c0whl = this.a;
        if (c0whl != null && !c0whl.LJ && !c0whl.LJFF) {
            QmiHandler.removeCallbacks2(c0whl.LJII, c0whl.LJIIIIZZ);
            c0whl.LIZ();
            c0whl.LJFF = true;
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.sd.act.SSActivity", "com_ss_android_sdk_activity_SSActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void W3() {
        if (this.a == null) {
            C0WHL c0whl = new C0WHL(this);
            this.a = c0whl;
            c0whl.LJI = false;
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(c0whl.LIZ.getWindow()));
            if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & 5380) != 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(c0whl.LIZ.getWindow()), iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility ^ 5380);
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C0WHO.LIZIZ(this, 0);
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(String str) {
        if (!isViewValid()) {
            return;
        }
        W3();
        this.a.LIZJ(0, str, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 48);
    }

    public void superOverridePendingTransition(int i, int i2) {
        super.overridePendingTransition(i, i2);
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomLongToast(int i, String str) {
        if (!isViewValid()) {
            return;
        }
        W3();
        this.a.LIZJ(i, str, 3500, 17);
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(int i, String str) {
        if (!isViewValid()) {
            return;
        }
        W3();
        this.a.LIZJ(i, str, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 17);
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(String str, int i, int i2) {
        if (!isViewValid()) {
            return;
        }
        W3();
        this.a.LIZJ(0, str, i, i2);
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(int i, String str, int i2, int i3) {
        if (!isViewValid()) {
            return;
        }
        W3();
        this.a.LIZJ(i, str, i2, i3);
    }
}
