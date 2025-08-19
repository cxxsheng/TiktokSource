package X;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* renamed from: X.0NtT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class ActivityC612480NtT extends AbsActivity implements InterfaceC612190Nt0 {
    public final C609880NpH a;
    public final Lazy b;

    public ActivityC612480NtT() {
        this(0);
    }

    public final ShoppingAsyncInflater W3() {
        return (ShoppingAsyncInflater) this.b.getValue();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.wi.ba.com.act.ECWindowBaseActivity", "com_bytedance_android_ec_window_base_common_activity_ECWindowBaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public ActivityC612480NtT(int i) {
        this.a = new C609880NpH();
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 73));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        ComponentName component;
        Intent intent2 = getIntent();
        C609880NpH c609880NpH = this.a;
        c609880NpH.getClass();
        if (intent2 != null && intent != null && (component = intent.getComponent()) != null) {
            try {
                if (InterfaceC612190Nt0.class.isAssignableFrom(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(component.getClassName()))) {
                    c609880NpH.LIZ(intent2, intent, "entrance_info");
                    c609880NpH.LIZ(intent2, intent, "ec_shop_inner_info");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.com.act.ECWindowDataChannel", "pas", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        super.startActivityForResult(intent, i, bundle);
    }
}
