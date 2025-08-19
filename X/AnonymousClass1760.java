package X;

import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IBattleRivalsWithTab;
import com.bytedance.android.livesdk.link.model.IGroupRivals;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.1760, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1760 {
    public static final int LIZIZ(IRivalRankRecommendResponse iRivalRankRecommendResponse) {
        IBattleRivalsWithTab tabRivals;
        Map<Long, IGroupRivals> groupRivals;
        IGroupRivals iGroupRivals;
        List<IBattleRival> rivals;
        if (iRivalRankRecommendResponse != null && (tabRivals = iRivalRankRecommendResponse.getTabRivals()) != null && (groupRivals = tabRivals.getGroupRivals()) != null && (iGroupRivals = groupRivals.get(Long.valueOf(IGroupRivals.GroupType.GroupFeedFollowed.ordinal()))) != null && (rivals = iGroupRivals.getRivals()) != null) {
            return rivals.size();
        }
        return 0;
    }

    public static final String LIZ(IRivalRankRecommendResponse iRivalRankRecommendResponse) {
        Map<Long, IGroupRivals> groupRivals;
        IGroupRivals iGroupRivals;
        Map<Long, IGroupRivals> groupRivals2;
        IGroupRivals iGroupRivals2;
        String imprId;
        if (iRivalRankRecommendResponse != null) {
            IBattleRivalsWithTab tabRivals = iRivalRankRecommendResponse.getTabRivals();
            if (tabRivals == null || (groupRivals2 = tabRivals.getGroupRivals()) == null || (iGroupRivals2 = groupRivals2.get(Long.valueOf(IGroupRivals.GroupType.GroupFeedFollowed.ordinal()))) == null || (imprId = iGroupRivals2.getImprId()) == null) {
                IBattleRivalsWithTab tabRivals2 = iRivalRankRecommendResponse.getTabRivals();
                if (tabRivals2 != null && (groupRivals = tabRivals2.getGroupRivals()) != null && (iGroupRivals = groupRivals.get(Long.valueOf(IGroupRivals.GroupType.GroupFeedRecommend.ordinal()))) != null) {
                    return iGroupRivals.getImprId();
                }
                return null;
            }
            return imprId;
        }
        return null;
    }

    public static final void LIZJ(C1148580fsz c1148580fsz, InterfaceC20901816k1 interfaceC20901816k1, int i, int i2, String str, String str2) {
        Long lValueOf;
        C20903316kG c20903316kGLLLIIII;
        C20903816kL c20903816kLN;
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        Long lValueOf2 = null;
        if (interfaceC20901816k1 != null && (c20903816kLN = interfaceC20901816k1.N()) != null) {
            lValueOf = Long.valueOf(c20903816kLN.LIZJ());
        } else {
            lValueOf = null;
        }
        c1148680ft9.LIZ("channel_id", String.valueOf(lValueOf));
        if (interfaceC20901816k1 != null && (c20903316kGLLLIIII = interfaceC20901816k1.LLLIIII()) != null) {
            lValueOf2 = Long.valueOf(c20903316kGLLLIIII.LJIIJJI());
        }
        c1148680ft9.LIZ("pk_id", String.valueOf(lValueOf2));
        c1148680ft9.LIZ("request_id", str);
        c1148680ft9.LIZ("tab_type", str2);
        c1148680ft9.LIZ("friends_cnt", String.valueOf(i));
        c1148680ft9.LIZ("total_friends_num", String.valueOf(i2));
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
    }
}
