package Y;

import X.C0Y5R;
import X.C897310Z1y;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.metrics.VideoPlayFinishEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class AObjectS742S0100000_21 implements Function2 {
    public final int $t;
    public Object l0;

    public static final Object invoke$0(AObjectS742S0100000_21 aObjectS742S0100000_21, Object obj, Object obj2) {
        ((C897310Z1y) aObjectS742S0100000_21.l0).getClass();
        return "/aweme/v1/music/search/";
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS742S0100000_21(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$2(AObjectS742S0100000_21 aObjectS742S0100000_21, Object obj, Object obj2) {
        ((VideoPlayFinishEvent) aObjectS742S0100000_21.l0).LIZLLL((String) obj, (String) obj2);
        return null;
    }

    public static final Object invoke$1(AObjectS742S0100000_21 aObjectS742S0100000_21, Object p1, Object obj) {
        RecyclerView.ViewHolder p2 = (RecyclerView.ViewHolder) obj;
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        ((C0Y5R) aObjectS742S0100000_21.l0).f.LJIILIIL(p2, p1);
        return Unit.INSTANCE;
    }
}
