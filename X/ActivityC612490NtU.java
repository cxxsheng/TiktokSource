package X;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* renamed from: X.0NtU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class ActivityC612490NtU extends AbsActivity implements C0NYR {
    public final C0NYS a;
    public final Lazy b;

    public ActivityC612490NtU() {
        this(0);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.com.act.ECStoreBaseActivity", "com_bytedance_android_ec_store_common_activity_ECStoreBaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public ActivityC612490NtU(int i) {
        this.a = new C0NYS();
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 48));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        ComponentName component;
        Intent intent2 = getIntent();
        C0NYS c0nys = this.a;
        c0nys.getClass();
        if (intent2 != null && intent != null && (component = intent.getComponent()) != null) {
            try {
                if (C0NYR.class.isAssignableFrom(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(component.getClassName()))) {
                    c0nys.LIZ(intent2, intent, "entrance_info");
                    c0nys.LIZ(intent2, intent, "ec_shop_inner_info");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.com.act.ecs109", "pas", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        super.startActivityForResult(intent, i, bundle);
    }
}
