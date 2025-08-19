package Y;

import X.C1867460yaT;
import android.os.Message;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import com.ss.android.ugc.aweme.socialnotice.bean.MultiNoticeResponse;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public class AObjectS330S0100000_41 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public AObjectS330S0100000_41(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS330S0100000_41 aObjectS330S0100000_41, Object obj) {
        Message message = (Message) aObjectS330S0100000_41.l0;
        CallScope callScope = (CallScope) obj;
        callScope.on(5, new AObjectS515S0100000_36(message, 5));
        return callScope.onDefault(new AObjectS519S0100000_41(message, 0));
    }

    public static final Object invoke$1(AObjectS330S0100000_41 aObjectS330S0100000_41, Object obj) {
        NoticeList noticeList = (NoticeList) aObjectS330S0100000_41.l0;
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new ARunnableS164S0000000_41(2));
        return callScope.onDefault(new ARunnableS377S0100000_41(noticeList, 6));
    }

    public static final Object invoke$2(AObjectS330S0100000_41 aObjectS330S0100000_41, Object obj) {
        C1867460yaT c1867460yaT = (C1867460yaT) aObjectS330S0100000_41.l0;
        CallScope callScope = (CallScope) obj;
        c1867460yaT.getClass();
        callScope.on(2, new ARunnableS377S0100000_41(c1867460yaT, 8));
        return callScope.onDefault(new ARunnableS377S0100000_41(c1867460yaT, 9));
    }

    public static final Object invoke$3(AObjectS330S0100000_41 aObjectS330S0100000_41, Object obj) {
        MultiNoticeResponse multiNoticeResponse = (MultiNoticeResponse) aObjectS330S0100000_41.l0;
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new ARunnableS147S0000000_10(11));
        return callScope.onDefault(new ARunnableS377S0100000_41(multiNoticeResponse, 13));
    }
}
