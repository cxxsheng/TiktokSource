package Y;

import com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment;
import kotlin.jvm.functions.Function0;

/* loaded from: classes48.dex */
public class AObjectS106S1100000_51 implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    public static final Object invoke$0(AObjectS106S1100000_51 aObjectS106S1100000_51) {
        return ((ProfileEditSignatureFragment) aObjectS106S1100000_51.l1).lambda$returnProfileInfo$14(aObjectS106S1100000_51.s0);
    }

    public static final Object invoke$1(AObjectS106S1100000_51 aObjectS106S1100000_51) {
        return ((ProfileEditSignatureFragment) aObjectS106S1100000_51.l1).lambda$returnProfileInfo$15(aObjectS106S1100000_51.s0);
    }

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

    public AObjectS106S1100000_51(ProfileEditSignatureFragment profileEditSignatureFragment, String str, int i) {
        this.$t = i;
        this.l1 = profileEditSignatureFragment;
        this.s0 = str;
    }
}
