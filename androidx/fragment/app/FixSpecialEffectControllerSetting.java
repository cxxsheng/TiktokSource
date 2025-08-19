package androidx.fragment.app;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@SettingsKey("fix_special_effect_controller_setting")
/* loaded from: classes14.dex */
public final class FixSpecialEffectControllerSetting {
    public static final FixSpecialEffectControllerSetting INSTANCE = new FixSpecialEffectControllerSetting();

    @Group
    public static final String[] LIZ = {"com.android.ttcjpaysdk.thirdparty.front.counter.activity.CJPayFrontETCounterActivity", "com.android.ttcjpaysdk.thirdparty.agreement.activity.CJPayAgreementActivity", "com.android.ttcjpaysdk.thirdparty.agreement.activity.CJPayAgreementBaseActivity", "com.android.ttcjpaysdk.thirdparty.front.counter.activity.CJPayFrontStandardCounterActivity", "com.android.ttcjpaysdk.thirdparty.supplementarysign.activity.CJPaySSBaseActivity", "com.android.ttcjpaysdk.bdpay.sign.view.SignOnlyActivity", "com.android.ttcjpaysdk.thirdparty.front.counter.dypay.activity.DyPayETActivity", "com.android.ttcjpaysdk.thirdparty.front.counter.dypay.activity.DyPayStandardActivity", "com.android.ttcjpaysdk.integrated.counter.activity.IntegratedCounterActivity", "com.android.ttcjpaysdk.bdpay.counter.outer.NewOuterCounterActivity", "com.android.ttcjpaysdk.verify.activity.DyVerifyActivity"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(0));

    public final List<String> getActivityList() {
        return (List) LIZIZ.getValue();
    }
}
