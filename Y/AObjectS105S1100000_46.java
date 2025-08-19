package Y;

import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.main.MainFragment;
import kotlin.jvm.functions.Function0;

/* loaded from: classes42.dex */
public class AObjectS105S1100000_46 implements Function0 {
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

    public static final Object invoke$0(AObjectS105S1100000_46 aObjectS105S1100000_46) {
        return ((MainFragment) aObjectS105S1100000_46.l1).uV(aObjectS105S1100000_46.s0);
    }

    public static final Object invoke$1(AObjectS105S1100000_46 aObjectS105S1100000_46) {
        return ((MainFragment) aObjectS105S1100000_46.l1).uV(aObjectS105S1100000_46.s0);
    }

    public static final Object invoke$2(AObjectS105S1100000_46 aObjectS105S1100000_46) {
        return ((MainFragment) aObjectS105S1100000_46.l1).uV(aObjectS105S1100000_46.s0);
    }

    public static final Object invoke$3(AObjectS105S1100000_46 aObjectS105S1100000_46) {
        return ((MainFragment) aObjectS105S1100000_46.l1).uV(aObjectS105S1100000_46.s0);
    }

    public static final Object invoke$4(AObjectS105S1100000_46 aObjectS105S1100000_46) {
        MainFragment mainFragment = (MainFragment) aObjectS105S1100000_46.l1;
        String str = aObjectS105S1100000_46.s0;
        mainFragment.getClass();
        PopViewManager.LJIIIIZZ(mainFragment, new String[]{"ActivityH5Registry"}, new AObjectS105S1100000_46(mainFragment, str, 2));
        return null;
    }

    public AObjectS105S1100000_46(MainFragment mainFragment, String str, int i) {
        this.$t = i;
        this.l1 = mainFragment;
        this.s0 = str;
    }
}
