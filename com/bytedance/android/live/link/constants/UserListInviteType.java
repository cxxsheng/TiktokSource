package com.bytedance.android.live.link.constants;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class UserListInviteType {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i, Map map) {
        if (map != null && map.get(Integer.valueOf(i)) != null) {
            Object obj = map.get(Integer.valueOf(i));
            Intrinsics.checkNotNull(obj);
            return (String) obj;
        }
        if (i != 20) {
            if (i != 21) {
                switch (i) {
                    case 0:
                        return "random";
                    case 1:
                        return "mutual_follow";
                    case 2:
                        return "recommend";
                    case 3:
                        return "recent";
                    case 4:
                        return "other_follow";
                    case 5:
                        return "search";
                    case 6:
                        return "hourly_rank";
                    case 7:
                        return "regional_rank";
                    case 8:
                        return "history";
                    case 9:
                        return "campaign";
                    case 10:
                        return "popularity_rank";
                    case 11:
                        return "best_invite_recomm";
                    case 12:
                        return "flex_activity";
                    case 13:
                        return "strategy_invite";
                    default:
                        switch (i) {
                            case 101:
                                return "random_follow";
                            case 102:
                                return "random_recommend";
                            case 103:
                                return "mixed_mutual_recommend";
                            case 104:
                                return "mixed_recommend";
                            case 105:
                                return "follow_and_pk";
                            case 106:
                                return "recommend_similar";
                            case 107:
                                return "near";
                            default:
                                return "other_follow";
                        }
                }
            }
            return "relink_player";
        }
        return "relink_team";
    }
}
