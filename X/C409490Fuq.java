package X;

import com.ss.android.ugc.aweme.im.abtest.IMSearchKeyWordRecentSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Fuq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409490Fuq {
    public static boolean LIZ;
    public static final List<C409440Ful> LIZIZ = new ArrayList();
    public static final LinkedHashMap<String, Integer> LIZJ = new LinkedHashMap<>();
    public static final int LIZLLL = 14;
    public static final int LJ = ((Number) IMSearchKeyWordRecentSettings.LIZ.getValue()).intValue();

    public static void LIZIZ() {
        long jLongValue;
        if (LIZ) {
            return;
        }
        LIZ = true;
        ((ArrayList) LIZIZ).clear();
        IMKevaConfig.Companion.getClass();
        List<C409440Ful> searchKeywordHistory = C1750190vXK.LIZ().getSearchKeywordHistory();
        if (searchKeywordHistory == null) {
            searchKeywordHistory = CollectionsKt__CollectionsKt.emptyList();
        }
        for (C409440Ful c409440Ful : searchKeywordHistory) {
            String strLIZ = c409440Ful.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            Long lLIZIZ = c409440Ful.LIZIZ();
            if (lLIZIZ != null) {
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = 0;
            }
            if (strLIZ.length() > 0 && jLongValue > System.currentTimeMillis() - 604800000) {
                ((ArrayList) LIZIZ).add(c409440Ful);
                LIZ(strLIZ);
            }
        }
        List<C409440Ful> list = LIZIZ;
        if (((ArrayList) list).size() < searchKeywordHistory.size()) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setSearchKeywordHistory(list);
        }
    }

    public static void LIZ(String str) {
        int iIntValue;
        LinkedHashMap<String, Integer> linkedHashMap = LIZJ;
        Integer num = linkedHashMap.get(str);
        if (num != null) {
            iIntValue = num.intValue();
            if (iIntValue > 0) {
                linkedHashMap.remove(str);
            }
        } else {
            iIntValue = 0;
        }
        linkedHashMap.put(str, Integer.valueOf(iIntValue + 1));
    }
}
