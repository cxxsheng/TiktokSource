package Y;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.video.simkit.LaunchMdlCacheHook;
import kotlin.jvm.functions.Function0;

/* loaded from: classes36.dex */
public class AObjectS44S0000000_40 implements Function0 {
    public final int $t;

    public static final Object invoke$2(AObjectS44S0000000_40 aObjectS44S0000000_40) {
        return "portrait";
    }

    public static final Object invoke$3(AObjectS44S0000000_40 aObjectS44S0000000_40) {
        return "pad";
    }

    public static final Object invoke$5(AObjectS44S0000000_40 aObjectS44S0000000_40) {
        return LaunchMdlCacheHook.a;
    }

    public static final Object invoke$6(AObjectS44S0000000_40 aObjectS44S0000000_40) {
        return Boolean.TRUE;
    }

    public static final Object invoke$7(AObjectS44S0000000_40 aObjectS44S0000000_40) {
        return Boolean.FALSE;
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
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS44S0000000_40 aObjectS44S0000000_40) {
        return Boolean.TRUE;
    }

    public static final Object invoke$1(AObjectS44S0000000_40 aObjectS44S0000000_40) {
        return Boolean.FALSE;
    }

    public static final Object invoke$4(AObjectS44S0000000_40 aObjectS44S0000000_40) {
        return Boolean.TRUE;
    }

    public AObjectS44S0000000_40(int i) {
        this.$t = i;
    }

    public static final Object invoke$8(AObjectS44S0000000_40 aObjectS44S0000000_40) {
        return Keva.getRepo("ab_repo_cold_boot");
    }
}
