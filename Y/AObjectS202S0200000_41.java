package Y;

import X.AnonymousClass1587;
import X.C155W;
import android.os.Message;
import com.ss.android.ugc.aweme.notice.api.bean.FollowTabNoticeEvent;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public class AObjectS202S0200000_41 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final Object invoke$0(AObjectS202S0200000_41 aObjectS202S0200000_41, Object obj) {
        Message message = (Message) aObjectS202S0200000_41.l0;
        FollowTabNoticeEvent followTabNoticeEvent = (FollowTabNoticeEvent) aObjectS202S0200000_41.l1;
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new ARunnableS172S0200000_41(message, followTabNoticeEvent, 6));
        return callScope.onDefault(new ARunnableS377S0100000_41(followTabNoticeEvent, 7));
    }

    public static final Object invoke$1(AObjectS202S0200000_41 aObjectS202S0200000_41, Object obj) {
        AnonymousClass1587 anonymousClass1587 = (AnonymousClass1587) aObjectS202S0200000_41.l0;
        C155W c155w = (C155W) aObjectS202S0200000_41.l1;
        CallScope callScope = (CallScope) obj;
        anonymousClass1587.getClass();
        callScope.on(2, new AObjectS344S0200000_41(anonymousClass1587, c155w, 0));
        return callScope.onDefault(new AObjectS344S0200000_41(anonymousClass1587, c155w, 1));
    }

    public AObjectS202S0200000_41(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
