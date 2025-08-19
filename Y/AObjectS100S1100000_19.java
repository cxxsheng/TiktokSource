package Y;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity;
import kotlin.jvm.functions.Function0;

/* loaded from: classes13.dex */
public class AObjectS100S1100000_19 implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS100S1100000_19 aObjectS100S1100000_19) {
        return String.format(((SettingAccountAndSafetyActivity) aObjectS100S1100000_19.l1).getString(R.string.__res_0x7f111f2a), aObjectS100S1100000_19.s0);
    }

    public static final Object invoke$1(AObjectS100S1100000_19 aObjectS100S1100000_19) {
        return String.format(((SettingAccountAndSafetyActivity) aObjectS100S1100000_19.l1).getString(R.string.__res_0x7f111f20), aObjectS100S1100000_19.s0);
    }

    public AObjectS100S1100000_19(SettingAccountAndSafetyActivity settingAccountAndSafetyActivity, String str, int i) {
        this.$t = i;
        this.l1 = settingAccountAndSafetyActivity;
        this.s0 = str;
    }
}
