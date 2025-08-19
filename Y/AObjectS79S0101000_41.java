package Y;

import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public class AObjectS79S0101000_41 implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS79S0101000_41 aObjectS79S0101000_41, Object obj) {
        NoticeList noticeList = (NoticeList) aObjectS79S0101000_41.l0;
        int i = aObjectS79S0101000_41.i1;
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new ARunnableS147S0000000_10(11));
        return callScope.onDefault(new ARunnableS46S0101000_41(noticeList, i, 1));
    }

    public static final Object invoke$1(AObjectS79S0101000_41 aObjectS79S0101000_41, Object obj) {
        List list = (List) aObjectS79S0101000_41.l0;
        int i = aObjectS79S0101000_41.i1;
        CallScope callScope = (CallScope) obj;
        callScope.on(1, new AObjectS89S0101000_41(list, i, 0));
        return callScope.onDefault(new AObjectS89S0101000_41(list, i, 1));
    }

    public AObjectS79S0101000_41(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
