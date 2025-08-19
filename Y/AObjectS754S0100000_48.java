package Y;

import X.C2262271DZu;
import X.C693502gU;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialGameCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialResultCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialShareCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class AObjectS754S0100000_48 implements Function2 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS754S0100000_48(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS754S0100000_48 aObjectS754S0100000_48, Object view, Object obj) {
        SessionInfo sessionInfo = (SessionInfo) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        C693502gU.LIZ("FacialGameCell-onClick", new ALambdaS573S0200000_48((FacialGameCellLogic) aObjectS754S0100000_48.l0, sessionInfo, 23));
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS754S0100000_48 aObjectS754S0100000_48, Object view, Object obj) {
        SessionInfo sessionInfo = (SessionInfo) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        C693502gU.LIZ("FacialResultCell-onClick", new ALambdaS573S0200000_48((FacialResultCellLogic) aObjectS754S0100000_48.l0, sessionInfo, 24));
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS754S0100000_48 aObjectS754S0100000_48, Object view, Object obj) {
        SessionInfo sessionInfo = (SessionInfo) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        C693502gU.LIZ("FacialShareCell-onClick-error", new ALambdaS573S0200000_48((FacialShareCellLogic) aObjectS754S0100000_48.l0, sessionInfo, 25));
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS754S0100000_48 aObjectS754S0100000_48, Object obj, Object obj2) {
        C2262271DZu c2262271DZu = (C2262271DZu) aObjectS754S0100000_48.l0;
        List list = (List) obj;
        Integer num = (Integer) obj2;
        if (c2262271DZu.s != null) {
            c2262271DZu.b1 = num.intValue();
            c2262271DZu.s.LLZLI(num.intValue(), list);
        }
        c2262271DZu.P0 = false;
        if ((list == null || list.isEmpty()) && !c2262271DZu.V0 && c2262271DZu.isEmpty() && !c2262271DZu.L0) {
            c2262271DZu.showEmptyView();
            return null;
        }
        c2262271DZu.v.reset();
        if (c2262271DZu.u1 || c2262271DZu.V0) {
            return null;
        }
        c2262271DZu.handleHasMore(false);
        return null;
    }
}
