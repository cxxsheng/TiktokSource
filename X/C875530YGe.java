package X;

import com.ss.android.ugc.aweme.discover.model.EcomInfo;
import com.ss.android.ugc.aweme.discover.model.ScoreTags;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YGe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875530YGe {
    public static Map LIZ(SearchUser searchUser) {
        EcomInfo eComInfo;
        List<ScoreTags> scoreTags;
        String str = null;
        if (searchUser == null || (eComInfo = searchUser.getEComInfo()) == null || (scoreTags = eComInfo.getScoreTags()) == null || scoreTags.isEmpty()) {
            return null;
        }
        Pair[] pairArr = new Pair[2];
        Intrinsics.checkNotNull(searchUser);
        EcomInfo eComInfo2 = searchUser.getEComInfo();
        Intrinsics.checkNotNull(eComInfo2);
        List<ScoreTags> scoreTags2 = eComInfo2.getScoreTags();
        Intrinsics.checkNotNull(scoreTags2);
        int type = scoreTags2.get(0).getType();
        if (type != 1) {
            if (type == 4) {
                str = "star";
            }
        } else {
            str = "douzuan";
        }
        pairArr[0] = TuplesKt.to("shop_credit", str);
        EcomInfo eComInfo3 = searchUser.getEComInfo();
        Intrinsics.checkNotNull(eComInfo3);
        List<ScoreTags> scoreTags3 = eComInfo3.getScoreTags();
        Intrinsics.checkNotNull(scoreTags3);
        pairArr[1] = TuplesKt.to("credit_score", scoreTags3.get(0).getText());
        return MapsKt__MapsKt.mapOf(pairArr);
    }
}
