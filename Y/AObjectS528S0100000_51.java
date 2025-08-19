package Y;

import com.ss.android.ugc.aweme.profile.ui.ProfileEditNicknameFragment;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditNicknameFragmentV2;
import kotlin.jvm.functions.Function0;

/* loaded from: classes48.dex */
public class AObjectS528S0100000_51 implements Function0 {
    public final int $t;
    public Object l0;

    public static final Object invoke$0(AObjectS528S0100000_51 aObjectS528S0100000_51) {
        return ((ProfileEditNicknameFragment) aObjectS528S0100000_51.l0).lambda$onStart$0();
    }

    public static final Object invoke$1(AObjectS528S0100000_51 aObjectS528S0100000_51) {
        return ((ProfileEditNicknameFragmentV2) aObjectS528S0100000_51.l0).lambda$onStart$0();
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

    public AObjectS528S0100000_51(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
