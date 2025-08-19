package X;

import com.ss.android.ugc.aweme.profile.model.CardEntiesInfo;
import com.ss.android.ugc.aweme.profile.model.CardEntriesInfoV3;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.ExpandCardInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.107s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192373107s {
    @JvmStatic
    public static final List<CardEntry> LIZ(User user) {
        List<CardEntry> defaultOrderCards;
        List<CardEntry> list;
        if (user == null) {
            return null;
        }
        if (!C10W6.LJIL(user)) {
            List<CardEntry> list2 = user.cardEntries;
            if (list2 != null) {
                return new ArrayList(list2);
            }
            return new ArrayList();
        }
        ExpandCardInfo expandCardInfo = user.cardEntriesInfoV3;
        if (expandCardInfo == null) {
            CardEntiesInfo cardEntiesInfo = user.cardEntriesInfo;
            if (cardEntiesInfo != null && (list = cardEntiesInfo.cardEntries) != null) {
                return new ArrayList(list);
            }
            return new ArrayList();
        }
        CardEntriesInfoV3 functionInfo = expandCardInfo.getFunctionInfo();
        if (functionInfo != null && (defaultOrderCards = functionInfo.getDefaultOrderCards()) != null) {
            return new ArrayList(defaultOrderCards);
        }
        return new ArrayList();
    }

    @JvmStatic
    public static final List<CardEntry> LIZIZ(User user) {
        if (user == null) {
            return null;
        }
        if (!C10W6.LJIL(user)) {
            List<CardEntry> list = user.cardEntries;
            if (list != null) {
                return new ArrayList(list);
            }
            return new ArrayList();
        }
        ExpandCardInfo expandCardInfo = user.cardEntriesInfoV3;
        if (expandCardInfo == null) {
            CardEntiesInfo cardEntiesInfo = user.cardEntriesInfo;
            if (cardEntiesInfo != null) {
                return C10RI.LIZJ(cardEntiesInfo.cardEntries, cardEntiesInfo.displayCardIds);
            }
            return new ArrayList();
        }
        CardEntriesInfoV3 functionInfo = expandCardInfo.getFunctionInfo();
        if (functionInfo != null) {
            return new ArrayList(C10RI.LIZJ(functionInfo.getDefaultOrderCards(), functionInfo.getDisplayCardIdList()));
        }
        return new ArrayList();
    }
}
