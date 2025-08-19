package Y;

import com.bytedance.bpea.cert.token.TokenCert;
import kotlin.jvm.functions.Function0;

/* loaded from: classes24.dex */
public class AObjectS37S0000000_29 implements Function0 {
    public final int $t;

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

    public AObjectS37S0000000_29(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS37S0000000_29 aObjectS37S0000000_29) {
        return TokenCert.with("bpea-familiar_face_to_face_getLocationCache");
    }

    public static final Object invoke$1(AObjectS37S0000000_29 aObjectS37S0000000_29) {
        return TokenCert.with("bpea-familiar_face_to_face_tryToLocate");
    }
}
