package Y;

import X.C158S;
import X.C1740710vI2;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class AObjectS89S0101000_41 implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static final Object invoke$1(AObjectS89S0101000_41 aObjectS89S0101000_41) {
        List list = (List) aObjectS89S0101000_41.l0;
        return C158S.b.fetchMultiNotice(GsonUtil.toJson(list), C1740710vI2.LJIIIIZZ(), 1, aObjectS89S0101000_41.i1);
    }

    public static final Object invoke$0(AObjectS89S0101000_41 aObjectS89S0101000_41) {
        List list = (List) aObjectS89S0101000_41.l0;
        return C158S.b.fetchMultiNotice(GsonUtil.toJson(list), C1740710vI2.LJIIIIZZ(), 1, aObjectS89S0101000_41.i1, IMInternalProxy.get().getNoticeService().LIZLLL());
    }

    public AObjectS89S0101000_41(List list, int i, int i2) {
        this.$t = i2;
        this.l0 = list;
        this.i1 = i;
    }
}
