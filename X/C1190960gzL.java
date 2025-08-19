package X;

import com.ss.android.ugc.aweme.search.mob.SearchSessionEndMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.session.StrategySessionManager;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gzL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190960gzL {
    public static String LIZIZ;
    public static String LIZJ;
    public static String LIZLLL;
    public static final C1190960gzL LIZ = new C1190960gzL();
    public static boolean LJ = true;
    public static final Set<Integer> LJFF = new LinkedHashSet();
    public static final Set<String> LJI = SetsKt__SetsKt.setOf((Object[]) new String[]{"search_enter_from", "search_enter_method", "search_author_id", "search_group_id", "search_session_id"});

    @JvmStatic
    public static final String LIZIZ() {
        String strLIZ;
        synchronized (LIZ) {
            strLIZ = LIZIZ;
            if (strLIZ == null) {
                strLIZ = C500380Jd3.LIZ();
            }
            LIZIZ = strLIZ;
            if (LJ) {
                LIZJ = strLIZ;
                LJ = false;
            }
        }
        return strLIZ;
    }

    public static void LIZ(int i) {
        String groupId;
        Set<Integer> set = LJFF;
        if (set.remove(Integer.valueOf(i)) && set.size() == 0) {
            if (((Boolean) StrategySessionManager.LIZIZ.getValue()).booleanValue()) {
                C1190970gzM c1190970gzM = StrategySessionManager.LIZ;
                if (c1190970gzM != null && StringExtKt.isNotNullOrEmpty(c1190970gzM.LIZJ)) {
                    SearchSessionEndMobEvent searchSessionEndMobEvent = new SearchSessionEndMobEvent();
                    searchSessionEndMobEvent.LJJI("dsp_case_id", "7394001533186082843");
                    SearchEnterParam searchEnterParam = c1190970gzM.LIZIZ;
                    if (searchEnterParam != null) {
                        groupId = searchEnterParam.getGroupId();
                    } else {
                        groupId = null;
                    }
                    searchSessionEndMobEvent.LJJI("last_feed_group_id", groupId);
                    searchSessionEndMobEvent.LJJLL(c1190970gzM.LIZJ);
                    searchSessionEndMobEvent.LJJZ(c1190970gzM.LIZLLL);
                    searchSessionEndMobEvent.LJJI("search_method_type", "back_feed");
                    searchSessionEndMobEvent.LJJI("search_session_id", c1190970gzM.LIZ);
                    searchSessionEndMobEvent.post();
                }
                StrategySessionManager.LIZ = null;
            }
            LIZLLL = LIZIZ;
            LIZIZ = null;
            LIZJ = null;
        }
    }

    public static void LIZLLL(String str, String str2) {
        C1190970gzM c1190970gzM;
        if (((Boolean) StrategySessionManager.LIZIZ.getValue()).booleanValue() && (c1190970gzM = StrategySessionManager.LIZ) != null) {
            c1190970gzM.LIZJ = str;
            c1190970gzM.LIZLLL = str2;
        }
    }

    public static void LIZJ(int i, SearchEnterParam searchEnterParam) {
        C1190970gzM c1190970gzM = StrategySessionManager.LIZ;
        String searchSessionId = LIZIZ();
        Intrinsics.checkNotNullParameter(searchSessionId, "searchSessionId");
        if (((Boolean) StrategySessionManager.LIZIZ.getValue()).booleanValue() && StrategySessionManager.LIZ == null) {
            StrategySessionManager.LIZ = new C1190970gzM(searchEnterParam, searchSessionId);
        }
        LJFF.add(Integer.valueOf(i));
    }
}
