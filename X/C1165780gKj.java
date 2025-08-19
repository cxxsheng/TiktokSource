package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.SearchResultActivityStack;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0gKj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165780gKj {
    public static final String LIZ = C1165780gKj.class.getCanonicalName();
    public static int LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static int LJFF;
    public static int LJI;
    public static int LJII;
    public static int LJIIIIZZ;
    public static int LJIIIZ;
    public static int LJIIJ;
    public static int LJIIJJI;
    public static int LJIIL;

    static {
        LJFF(null);
    }

    public static int LIZIZ(String str) {
        return LIZ((FragmentActivity) SearchResultActivityStack.LIZ(), str);
    }

    public static String LJ(int i) {
        TabFeedModel tabFeedModelZk1;
        FragmentActivity fragmentActivity = (FragmentActivity) SearchResultActivityStack.LIZ();
        List<TabFeedModel> listLIZLLL = LIZLLL(fragmentActivity);
        if (!C619602Nb.LIZ(listLIZLLL)) {
            if (i >= listLIZLLL.size() || i < 0) {
                return "";
            }
            return listLIZLLL.get(i).getTabType();
        }
        if (fragmentActivity == null || (tabFeedModelZk1 = C1163990gHq.LIZ(fragmentActivity).Zk1(i)) == null) {
            return "";
        }
        return tabFeedModelZk1.getTabType();
    }

    public static List<TabFeedModel> LIZLLL(Context context) {
        SearchEnterParam searchEnterParamBl1 = C1164630gIs.bl1((FragmentActivity) context);
        if (searchEnterParamBl1 != null && searchEnterParamBl1.getSearchStyle() != null) {
            String searchStyle = searchEnterParamBl1.getSearchStyle();
            int iHashCode = searchStyle.hashCode();
            if (iHashCode != -1039745817) {
                if (iHashCode != 926934164) {
                    if (iHashCode == 1216225589 && searchStyle.equals("user_profile")) {
                        C0ZA5.LIZ.getClass();
                        List list = C0ZA5.LIZLLL;
                        if (list == null) {
                            return C0ZA5.LIZIZ;
                        }
                        return list;
                    }
                } else if (searchStyle.equals("history")) {
                    C0ZA5.LIZ.getClass();
                    return C0ZA5.LIZJ;
                }
            } else {
                searchStyle.equals(LiveAudienceAvatarConfig.DEFAULT);
            }
            return C899060Z8r.LIZ;
        }
        return C899060Z8r.LIZ;
    }

    public static void LJFF(Context context) {
        FragmentActivity fragmentActivity;
        HashMap map = new HashMap();
        if (context != null && (context instanceof SearchResultActivity)) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = (FragmentActivity) SearchResultActivityStack.LIZ();
        }
        if (fragmentActivity != null) {
            List<TabFeedModel> listLIZLLL = LIZLLL(fragmentActivity);
            if (C619602Nb.LIZ(listLIZLLL)) {
                listLIZLLL = C1163990gHq.LIZ(fragmentActivity).m9();
            }
            if (listLIZLLL != null) {
                for (int i = 0; i < listLIZLLL.size(); i++) {
                    map.put(listLIZLLL.get(i).tabType, Integer.valueOf(i));
                }
            }
        }
        LIZIZ = LIZJ("general", map);
        LIZJ = LIZJ(UGCMonitor.TYPE_VIDEO, map);
        LIZLLL = LIZJ("user", map);
        LJFF = LIZJ("music", map);
        LJI = LIZJ("hashtag", map);
        LJ = LIZJ("poi", map);
        LJII = LIZJ("goods", map);
        LJIIIIZZ = LIZJ("live", map);
        LJIIIZ = LIZJ("experience", map);
        LJIIJ = LIZJ("image", map);
        LJIIJJI = LIZJ("synthesis", map);
        LJIIL = LIZJ("ai", map);
        C1165590gKQ.LIZ = LIZIZ;
        C1165590gKQ.LIZIZ = LIZJ;
        C1165590gKQ.LIZJ = LIZLLL;
        C1165590gKQ.LIZLLL = LJFF;
        C1165590gKQ.LJ = LJI;
    }

    public static int LIZJ(String str, Map<String, Integer> map) {
        Integer num;
        HashMap map2 = (HashMap) map;
        if (map2.containsKey(str) && (num = (Integer) map2.get(str)) != null) {
            return num.intValue();
        }
        return -1;
    }

    public static int LIZ(FragmentActivity fragmentActivity, String str) {
        if (fragmentActivity == null) {
            C1181120gjT.LIZ(LIZ, "get page index : fragmentactivity is null");
            return -1;
        }
        List<TabFeedModel> listLIZLLL = LIZLLL(fragmentActivity);
        if (!C619602Nb.LIZ(listLIZLLL)) {
            for (int i = 0; i < listLIZLLL.size(); i++) {
                TabFeedModel tabFeedModel = listLIZLLL.get(i);
                if (tabFeedModel.getTabType().equals(str)) {
                    if (tabFeedModel.getFeedType() == null) {
                        return tabFeedModel.getFeedType().intValue();
                    }
                    return i;
                }
            }
        }
        return C1163990gHq.LIZ(fragmentActivity).z80(str);
    }
}
