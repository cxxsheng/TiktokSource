package Y;

import X.C1672940tWj;
import X.C19759112Ck;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function0;

/* loaded from: classes35.dex */
public class AObjectS517S0100000_39 implements Function0 {
    public final int $t;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS517S0100000_39 aObjectS517S0100000_39) {
        return ((C19759112Ck) aObjectS517S0100000_39.l0).LJ.LIZLLL();
    }

    public static final Object invoke$1(AObjectS517S0100000_39 aObjectS517S0100000_39) {
        Aweme aweme = (Aweme) aObjectS517S0100000_39.l0;
        int i = C1672940tWj.LIZ;
        int size = aweme.images.size();
        boolean z = true;
        if (i < size - 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$2(AObjectS517S0100000_39 aObjectS517S0100000_39) {
        Aweme aweme = (Aweme) aObjectS517S0100000_39.l0;
        int i = C1672940tWj.LIZ;
        int size = aweme.images.size();
        boolean z = true;
        if (i < size - 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$3(AObjectS517S0100000_39 aObjectS517S0100000_39) {
        Aweme aweme = (Aweme) aObjectS517S0100000_39.l0;
        int i = C1672940tWj.LIZ;
        int size = aweme.images.size();
        boolean z = true;
        if (i < size - 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public AObjectS517S0100000_39(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
