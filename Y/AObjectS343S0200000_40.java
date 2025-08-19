package Y;

import X.C19889412l7;
import X.C20279914Gs;
import X.C871930Y2i;
import android.util.DisplayMetrics;
import android.view.Display;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import kotlin.jvm.functions.Function0;

/* loaded from: classes36.dex */
public class AObjectS343S0200000_40 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final Object invoke$0(AObjectS343S0200000_40 aObjectS343S0200000_40) {
        C19889412l7 c19889412l7 = (C19889412l7) aObjectS343S0200000_40.l0;
        PlayerEvent playerEvent = (PlayerEvent) aObjectS343S0200000_40.l1;
        c19889412l7.getClass();
        c19889412l7.LJJIIJ(new C871930Y2i(0, playerEvent.LIZJ));
        return null;
    }

    public static final Object invoke$1(AObjectS343S0200000_40 aObjectS343S0200000_40) {
        Display display = (Display) aObjectS343S0200000_40.l0;
        DisplayMetrics displayMetrics = (DisplayMetrics) aObjectS343S0200000_40.l1;
        display.getRealMetrics(displayMetrics);
        C20279914Gs.LJ = displayMetrics.heightPixels + C20279914Gs.LJFF;
        return null;
    }

    public static final Object invoke$2(AObjectS343S0200000_40 aObjectS343S0200000_40) {
        Display display = (Display) aObjectS343S0200000_40.l0;
        DisplayMetrics displayMetrics = (DisplayMetrics) aObjectS343S0200000_40.l1;
        display.getMetrics(displayMetrics);
        C20279914Gs.LJ = displayMetrics.heightPixels;
        return null;
    }

    public AObjectS343S0200000_40(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
