package Y;

import X.C0LMC;
import X.C1740710vI2;
import X.C1866710yZG;
import X.C546130LNg;
import X.C574460MYf;
import X.InterfaceC2246511Cpa;
import android.os.Bundle;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.outshare.OutShareBackFlowCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.group.review.EnterGroupReviewModel;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public class AObjectS495S0100000_13 implements Function0 {
    public final int $t;
    public Object l0;

    public static final Object invoke$4(AObjectS495S0100000_13 aObjectS495S0100000_13) {
        return (Bundle) aObjectS495S0100000_13.l0;
    }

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
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static final Object invoke$5(AObjectS495S0100000_13 aObjectS495S0100000_13) {
        ((C574460MYf) aObjectS495S0100000_13.l0).getClass();
        C1740710vI2.LJ();
        return null;
    }

    public static final Object invoke$0(AObjectS495S0100000_13 aObjectS495S0100000_13) {
        boolean z;
        Bundle bundle = (Bundle) aObjectS495S0100000_13.l0;
        if (bundle != null && bundle.getBoolean("forbid_rebuild")) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$2(AObjectS495S0100000_13 aObjectS495S0100000_13) {
        QmiHandler.removeMessages2(((EnterGroupReviewModel) aObjectS495S0100000_13.l0).g, 5);
        ((EnterGroupReviewModel) aObjectS495S0100000_13.l0).g.sendEmptyMessageDelayed(5, 100L);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS495S0100000_13 aObjectS495S0100000_13) {
        C0LMC c0lmc = (C0LMC) aObjectS495S0100000_13.l0;
        c0lmc.getClass();
        return new C546130LNg(c0lmc.getCurrentAwemeId(), c0lmc.mCurrentPosition, c0lmc.param.getSearchId());
    }

    public static final Object invoke$1(AObjectS495S0100000_13 aObjectS495S0100000_13) {
        String activityType;
        InterfaceC2246511Cpa experimentService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getExperimentService();
        SystemContent content = ((OutShareBackFlowCellLogic) aObjectS495S0100000_13.l0).getContent();
        String str = null;
        if (content != null) {
            activityType = content.getActivityType();
        } else {
            activityType = null;
        }
        Map<String, String> mapLIZLLL = experimentService.LIZLLL(activityType);
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("chat_type", "private");
        pairArr[1] = TuplesKt.to("to_user_id", ((OutShareBackFlowCellLogic) aObjectS495S0100000_13.l0).getSessionInfo().getSingleChatFromUserId());
        pairArr[2] = TuplesKt.to("conversation_id", ((OutShareBackFlowCellLogic) aObjectS495S0100000_13.l0).getSessionInfo().getConversationId());
        if (mapLIZLLL != null) {
            str = mapLIZLLL.get("activity_name");
        }
        pairArr[3] = TuplesKt.to("chat_game_type", str);
        pairArr[4] = TuplesKt.to("notice_type", "reflux_chat_notice");
        C1866710yZG.LJFF("chat_group_notice_show", MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    public AObjectS495S0100000_13(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
