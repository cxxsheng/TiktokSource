package Y;

import com.bytedance.caijing.sdk.biz.googleiap.api.CJIAPService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.jvm.functions.Function0;

/* loaded from: classes35.dex */
public class AObjectS43S0000000_39 implements Function0 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public AObjectS43S0000000_39(int i) {
        this.$t = i;
    }

    public static final Object invoke$1(AObjectS43S0000000_39 aObjectS43S0000000_39) {
        return AppContextManager.INSTANCE.getFeedbackAppKey();
    }

    public static final Object invoke$0(AObjectS43S0000000_39 aObjectS43S0000000_39) {
        return Boolean.valueOf(PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy());
    }

    public static final Object invoke$2(AObjectS43S0000000_39 aObjectS43S0000000_39) {
        return CJServiceManager.INSTANCE.getService(CJIAPService.class);
    }
}
