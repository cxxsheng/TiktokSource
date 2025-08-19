package Y;

import X.C840820Wrt;
import X.C852720XQl;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.common.ability.AppContextAbility;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.jvm.functions.Function0;

/* loaded from: classes14.dex */
public class AObjectS29S0000000_20 implements Function0 {
    public final int $t;

    public static final Object invoke$0(AObjectS29S0000000_20 aObjectS29S0000000_20) {
        return "https://api.amemv.com/draft/douyin_search_agreement/third_party_data_sharing_list.html?hide_nav_bar=1";
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public AObjectS29S0000000_20(int i) {
        this.$t = i;
    }

    public static final Object invoke$1(AObjectS29S0000000_20 aObjectS29S0000000_20) {
        return C852720XQl.LIZIZ.LIZ();
    }

    public static final Object invoke$4(AObjectS29S0000000_20 aObjectS29S0000000_20) {
        return AppContextAbility.LIZ();
    }

    public static final Object invoke$2(AObjectS29S0000000_20 aObjectS29S0000000_20) {
        PrivacyPolicyAgreementUtils privacyPolicyAgreementUtils = PrivacyPolicyAgreementUtils.LIZ;
        return KevaSpAopHook.getSharedPreferences(C840820Wrt.LIZJ(), "MainTabPreferences", 0);
    }

    public static final Object invoke$3(AObjectS29S0000000_20 aObjectS29S0000000_20) {
        return new View(AppContextManager.INSTANCE.getApplicationContext());
    }
}
