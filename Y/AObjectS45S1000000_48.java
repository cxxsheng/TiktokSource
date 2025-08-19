package Y;

import com.ss.android.ugc.aweme.main.PrivacyPolicyDialog;
import kotlin.jvm.functions.Function0;

/* loaded from: classes44.dex */
public class AObjectS45S1000000_48 implements Function0 {
    public final int $t;
    public String s0;

    public static final Object invoke$0(AObjectS45S1000000_48 aObjectS45S1000000_48) {
        return PrivacyPolicyDialog.lambda$isBaiduChannel$14(aObjectS45S1000000_48.s0);
    }

    public static final Object invoke$1(AObjectS45S1000000_48 aObjectS45S1000000_48) {
        return PrivacyPolicyDialog.lambda$isBaiduChannel$15(aObjectS45S1000000_48.s0);
    }

    public static final Object invoke$2(AObjectS45S1000000_48 aObjectS45S1000000_48) {
        return PrivacyPolicyDialog.lambda$isBaiduChannel$16(aObjectS45S1000000_48.s0);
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
            default:
                return null;
        }
    }

    public AObjectS45S1000000_48(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
