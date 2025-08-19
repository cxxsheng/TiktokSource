package Y;

import X.C21041817Ft;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class AObjectS489S0100000_6 implements Function0 {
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
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS489S0100000_6 aObjectS489S0100000_6) {
        return Integer.valueOf(((RevSeiFrame) aObjectS489S0100000_6.l0).LIZ.hashCode());
    }

    public static final Object invoke$1(AObjectS489S0100000_6 aObjectS489S0100000_6) {
        JSONObject jSONObjectLIZJ = ((RevSeiFrame) aObjectS489S0100000_6.l0).LIZJ();
        if (jSONObjectLIZJ != null) {
            return C21041817Ft.LIZ(jSONObjectLIZJ);
        }
        return null;
    }

    public static final Object invoke$2(AObjectS489S0100000_6 aObjectS489S0100000_6) {
        return Integer.valueOf(StringsKt__StringsKt.indexOf$default((CharSequence) ((RevSeiFrame) aObjectS489S0100000_6.l0).LIZ, "app_data", 0, false, 6, (Object) null));
    }

    public AObjectS489S0100000_6(RevSeiFrame revSeiFrame, int i) {
        this.$t = i;
        this.l0 = revSeiFrame;
    }
}
