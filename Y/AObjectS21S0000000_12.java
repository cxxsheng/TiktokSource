package Y;

import X.C765500Tth;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeLongLinkServiceImpl;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.Random;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public class AObjectS21S0000000_12 implements Function0 {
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
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public AObjectS21S0000000_12(int i) {
        this.$t = i;
    }

    public static final Object invoke$1(AObjectS21S0000000_12 aObjectS21S0000000_12) {
        throw new IllegalArgumentException("creationId is necessarilly!!");
    }

    public static final Object invoke$3(AObjectS21S0000000_12 aObjectS21S0000000_12) {
        return new Random();
    }

    public static final Object invoke$0(AObjectS21S0000000_12 aObjectS21S0000000_12) {
        DowngradeLongLinkServiceImpl.LIZJ().LIZIZ();
        return null;
    }

    public static final Object invoke$2(AObjectS21S0000000_12 aObjectS21S0000000_12) {
        return AVServiceImpl.LIZ().shortVideoDir();
    }

    public static final Object invoke$4(AObjectS21S0000000_12 aObjectS21S0000000_12) {
        CreativeStyleToastFactory.LIZJ(C765500Tth.LIZIZ(), "(only show debug) nle update isForce=");
        return null;
    }
}
