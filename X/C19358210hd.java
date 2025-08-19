package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.FollowSourceService;
import com.ss.android.ugc.aweme.service.RelationService;
import com.xiaomi.push.BuildConfig;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19358210hd {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static int LIZ(C19348710g6 c19348710g6) {
        int awemeType;
        int awemeType2;
        HashMap<String, String> mobParams;
        String str;
        HashMap<String, String> mobParams2;
        Aweme aweme;
        if (c19348710g6 == null) {
            return -1;
        }
        if (C217200lr.LIZ) {
            int i = c19348710g6.LJJJJ;
            if (i == -1) {
                String str2 = c19348710g6.LJII;
                String str3 = c19348710g6.LJFF;
                String str4 = c19348710g6.LJIJ;
                String str5 = c19348710g6.LIZ;
                String str6 = c19348710g6.LJJJIL;
                Aweme aweme2 = c19348710g6.LIZIZ;
                if (aweme2 != null) {
                    awemeType2 = aweme2.getAwemeType();
                } else {
                    awemeType2 = c19348710g6.LIZLLL;
                }
                if (TextUtils.equals(str3, "homepage_hot") && (aweme = c19348710g6.LIZIZ) != null && aweme.recallType == 3) {
                    return 5713;
                }
                if (TextUtils.equals(str3, "homepage_hot") && (awemeType2 == 101 || awemeType2 == 105)) {
                    return 1316;
                }
                if (!Intrinsics.areEqual(str2, "card_head") && !Intrinsics.areEqual(str2, "recommend_card")) {
                    if (Intrinsics.areEqual(str2, "face_to_face")) {
                        return 201903;
                    }
                    if (Intrinsics.areEqual(str2, "familiar_scan")) {
                        return 1724;
                    }
                    if (Intrinsics.areEqual(str2, "rec_user") && Intrinsics.areEqual(str4, "homepage_follow")) {
                        return 5825;
                    }
                    if (c19348710g6.LJIILIIL && TextUtils.equals(c19348710g6.LJFF, "homepage_follow")) {
                        return 25;
                    }
                    if (Intrinsics.areEqual(str4, "video_like_list")) {
                        switch (str6.hashCode()) {
                            case -1842036323:
                                if (!str6.equals("homepage_fresh")) {
                                    return 28;
                                }
                                return 2815;
                            case -1289597002:
                                if (!str6.equals("homepage_familiar")) {
                                    return 28;
                                }
                                return 2824;
                            case -1271119582:
                                if (!str6.equals("homepage_follow")) {
                                    return 28;
                                }
                                return 2825;
                            case -562830579:
                                if (!str6.equals("personal_homepage")) {
                                    return 28;
                                }
                                return 2831;
                            case 809483594:
                                if (!str6.equals("others_homepage")) {
                                    return 28;
                                }
                                return 2819;
                            case 1691937916:
                                if (!str6.equals("homepage_hot")) {
                                    return 28;
                                }
                                return 2813;
                            default:
                                return 28;
                        }
                    }
                    if (Intrinsics.areEqual(str4, "video_play_list")) {
                        switch (str6.hashCode()) {
                            case -1289597002:
                                if (!str6.equals("homepage_familiar")) {
                                    return 29;
                                }
                                return 2924;
                            case -1271119582:
                                if (!str6.equals("homepage_follow")) {
                                    return 29;
                                }
                                return 2925;
                            case -562830579:
                                if (!str6.equals("personal_homepage")) {
                                    return 29;
                                }
                                return 2931;
                            case 1691937916:
                                if (!str6.equals("homepage_hot")) {
                                    return 29;
                                }
                                return 2913;
                            default:
                                return 29;
                        }
                    }
                    if (Intrinsics.areEqual(str4, UGCMonitor.EVENT_COMMENT)) {
                        switch (str6.hashCode()) {
                            case -1842036323:
                                if (!str6.equals("homepage_fresh")) {
                                    return 26;
                                }
                                return 2615;
                            case -1289597002:
                                if (!str6.equals("homepage_familiar")) {
                                    return 26;
                                }
                                return 2624;
                            case -1271119582:
                                if (!str6.equals("homepage_follow")) {
                                    return 26;
                                }
                                return 2625;
                            case -562830579:
                                if (!str6.equals("personal_homepage")) {
                                    return 26;
                                }
                                return 2631;
                            case 625896011:
                                if (!str6.equals("homepage_hangout")) {
                                    return 26;
                                }
                                return 56;
                            case 809483594:
                                if (!str6.equals("others_homepage")) {
                                    return 26;
                                }
                                return 2619;
                            case 1691937916:
                                if (!str6.equals("homepage_hot")) {
                                    return 26;
                                }
                                return 2613;
                            default:
                                return 26;
                        }
                    }
                    if (Intrinsics.areEqual(str4, "search_result")) {
                        if (Intrinsics.areEqual(str2, "main_head")) {
                            return 1402;
                        }
                        return 14;
                    }
                    if (!Intrinsics.areEqual(str4, "familiar_search_result") && !Intrinsics.areEqual(str4, "homepage_icon_friends_search_result")) {
                        if (Intrinsics.areEqual(str4, "personal_homepage_search_result")) {
                            return 1431;
                        }
                        if (Intrinsics.areEqual(str5, "video_at")) {
                            switch (str6.hashCode()) {
                                case -1842036323:
                                    if (!str6.equals("homepage_fresh")) {
                                        return 32;
                                    }
                                    return 3215;
                                case -1289597002:
                                    if (!str6.equals("homepage_familiar")) {
                                        return 32;
                                    }
                                    return 3224;
                                case -1271119582:
                                    if (!str6.equals("homepage_follow")) {
                                        return 32;
                                    }
                                    return 3225;
                                case -562830579:
                                    if (!str6.equals("personal_homepage")) {
                                        return 32;
                                    }
                                    return 3231;
                                case 809483594:
                                    if (!str6.equals("others_homepage")) {
                                        return 32;
                                    }
                                    return 3219;
                                case 1691937916:
                                    if (!str6.equals("homepage_hot")) {
                                        return 32;
                                    }
                                    return 3213;
                                default:
                                    return 32;
                            }
                        }
                        if (Intrinsics.areEqual(c19348710g6.LJJI, "big_card") && Intrinsics.areEqual(str3, "others_homepage")) {
                            return 1213;
                        }
                        if (c19348710g6.LJJJI) {
                            Aweme aweme3 = c19348710g6.LIZIZ;
                            if (aweme3 != null && (mobParams = aweme3.getMobParams()) != null && mobParams.get("gd_label") != null) {
                                Aweme aweme4 = c19348710g6.LIZIZ;
                                if (aweme4 != null && (mobParams2 = aweme4.getMobParams()) != null) {
                                    str = mobParams2.get("is_outer_push");
                                } else {
                                    str = null;
                                }
                                if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                                    if (str3 == null) {
                                        return 39;
                                    }
                                    switch (str3.hashCode()) {
                                        case -1289597002:
                                            if (!str3.equals("homepage_familiar")) {
                                                return 39;
                                            }
                                            return 3924;
                                        case -1271119582:
                                            if (!str3.equals("homepage_follow")) {
                                                return 39;
                                            }
                                            return 3925;
                                        case 1090594823:
                                            if (!str3.equals(BuildConfig.BUILD_TYPE)) {
                                                return 39;
                                            }
                                            return 3918;
                                        case 1691937916:
                                            if (!str3.equals("homepage_hot")) {
                                                return 39;
                                            }
                                            return 3913;
                                        default:
                                            return 39;
                                    }
                                }
                            }
                            if (Intrinsics.areEqual(str3, "homepage_hot")) {
                                return 2013;
                            }
                            if (Intrinsics.areEqual(str3, "homepage_familiar")) {
                                return 2024;
                            }
                            return 20;
                        }
                        Aweme aweme5 = c19348710g6.LIZIZ;
                        if (aweme5 != null && aweme5.getAid() != null && RelationService.INSTANCE.isRecUserBigCard(aweme5)) {
                            if (!Intrinsics.areEqual(str3, "homepage_familiar")) {
                                return 1213;
                            }
                            return 122403;
                        }
                        if (Intrinsics.areEqual(str6, "profile_visitor_list")) {
                            return 33;
                        }
                        if (Intrinsics.areEqual(str4, "coin_task")) {
                            return 44;
                        }
                        if (Intrinsics.areEqual(c19348710g6.LJJZZIII, "rec_fd_card")) {
                            return 6627;
                        }
                        RelationService.INSTANCE.followService().LIZ();
                        return C19358410hf.LIZ.LIZ(c19348710g6.LJFF);
                    }
                    return 1424;
                }
                return 12;
            }
            return i;
        }
        FollowSourceService followSourceService = FollowSourceService.INSTANCE;
        C1966807gN c1966807gN = new C1966807gN();
        C19358310he c19358310he = new C19358310he();
        c19358310he.LIZ = c19348710g6.LJII;
        c19358310he.LIZIZ = c19348710g6.LJFF;
        c19358310he.LIZJ = c19348710g6.LIZ;
        c19358310he.LIZLLL = c19348710g6.LJJJIL;
        Aweme aweme6 = c19348710g6.LIZIZ;
        if (aweme6 != null) {
            awemeType = aweme6.getAwemeType();
        } else {
            awemeType = c19348710g6.LIZLLL;
        }
        c19358310he.LJ = awemeType;
        c19358310he.LJFF = c19348710g6.LJIILIIL;
        c19358310he.LJI = c19348710g6.LJJI;
        c19358310he.LJII = c19348710g6.LJJJI;
        c19358310he.LJIIIIZZ = c19348710g6.LJJJJ;
        c19358310he.LJIIIZ = c19348710g6.LJJZZIII;
        c19358310he.LJIIJ = c19348710g6.LIZIZ;
        C1964607g1 c1964607g1 = c1966807gN.LIZ;
        c1964607g1.LIZLLL = c19358310he;
        return followSourceService.getFollowFromPreTypeInProfile(c1964607g1);
    }
}
