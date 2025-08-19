package Y;

import X.C158S;
import X.C1740710vI2;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class AObjectS10S1101000_41 implements Function0 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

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

    public static final Object invoke$1(AObjectS10S1101000_41 aObjectS10S1101000_41) {
        List list = (List) aObjectS10S1101000_41.l1;
        return C158S.b.fetchMultiNoticeWithUnread(GsonUtil.toJson(list), C1740710vI2.LJIIIIZZ(), 1, aObjectS10S1101000_41.i2, aObjectS10S1101000_41.s0);
    }

    public static final Object invoke$0(AObjectS10S1101000_41 aObjectS10S1101000_41) {
        List list = (List) aObjectS10S1101000_41.l1;
        return C158S.b.fetchMultiNoticeWithUnread(GsonUtil.toJson(list), C1740710vI2.LJIIIIZZ(), 1, aObjectS10S1101000_41.i2, aObjectS10S1101000_41.s0, IMInternalProxy.get().getNoticeService().LIZLLL());
    }

    public AObjectS10S1101000_41(List list, int i, String str, int i2) {
        this.$t = i2;
        this.l1 = list;
        this.i2 = i;
        this.s0 = str;
    }
}
