package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;

/* renamed from: X.10hf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19358410hf {
    public static final C19358410hf LIZ = new C19358410hf();

    public final int LIZ(String str) {
        if (str == null) {
            return 0;
        }
        switch (str.hashCode()) {
            case -2026708222:
                if (!str.equals("follow_rec")) {
                    return 0;
                }
                return 12;
            case -1842036323:
                if (!str.equals("homepage_fresh")) {
                    return 0;
                }
                return 15;
            case -1837340746:
                if (!str.equals("livesdk_co_play")) {
                    return 0;
                }
                return 71;
            case -1289597002:
                if (!str.equals("homepage_familiar")) {
                    return 0;
                }
                return 24;
            case -1286505224:
                if (!str.equals("message_fans")) {
                    return 0;
                }
                return 7;
            case -1271119582:
                if (!str.equals("homepage_follow")) {
                    return 0;
                }
                return 25;
            case -1165154881:
                if (!str.equals("face_to_face")) {
                    return 0;
                }
                return 201903;
            case -719001622:
                if (!str.equals("refining")) {
                    return 0;
                }
                return 51;
            case -710131922:
                if (!str.equals("search_sug")) {
                    return 0;
                }
                return 14;
            case -612351174:
                if (!str.equals("phone_number")) {
                    return 0;
                }
                return 4;
            case -182649969:
                if (!str.equals("other_fans")) {
                    return 0;
                }
                return 11;
            case -121207376:
                if (!str.equals("discovery")) {
                    return 0;
                }
                return 2;
            case -6753043:
                if (!str.equals("share_user_info_card")) {
                    return 0;
                }
                return 21;
            case 3052376:
                if (!str.equals("chat")) {
                    return 0;
                }
                return 8;
            case 3135424:
                if (!str.equals("fans")) {
                    return 0;
                }
                return 9;
            case 3322092:
                if (!str.equals("live")) {
                    return 0;
                }
                return 16;
            case 3524221:
                if (!str.equals("scan")) {
                    return 0;
                }
                return 17;
            case 36425254:
                if (!str.equals("time_line")) {
                    return 0;
                }
                return 51;
            case 101075007:
                if (!str.equals("token_find")) {
                    return 0;
                }
                return 6;
            case 110541305:
                if (!str.equals("token")) {
                    return 0;
                }
                return 6;
            case 215764042:
                if (!str.equals("categorized_city_poi")) {
                    return 0;
                }
                return 15;
            case 452151140:
                if (!str.equals("poi_page")) {
                    return 0;
                }
                return 15;
            case 625896011:
                if (!str.equals("homepage_hangout")) {
                    return 0;
                }
                return 56;
            case 641484226:
                if (!str.equals("knowledge_player")) {
                    return 0;
                }
                return 60;
            case 765915793:
                if (!str.equals("following")) {
                    return 0;
                }
                return 34;
            case 809483594:
                if (!str.equals("others_homepage")) {
                    return 0;
                }
                return 19;
            case 954925063:
                if (!str.equals("message")) {
                    return 0;
                }
                return 8;
            case 998835423:
                if (!str.equals("general_search")) {
                    return 0;
                }
                return 14;
            case 1234580717:
                if (!str.equals("discovery_recommend")) {
                    return 0;
                }
                return 12;
            case 1425879700:
                if (!str.equals("search_result")) {
                    return 0;
                }
                return 14;
            case 1605556258:
                if (!str.equals("other_following")) {
                    return 0;
                }
                return 10;
            case 1691937916:
                if (!str.equals("homepage_hot")) {
                    return 0;
                }
                return 13;
            case 1839865103:
                if (!str.equals("find_friends")) {
                    return 0;
                }
                return 12;
            default:
                return 0;
        }
    }

    public final int LIZIZ(String str, RelationDynamicLabel relationDynamicLabel) {
        if (TextUtils.equals(str, "homepage_hot")) {
            if (relationDynamicLabel != null && relationDynamicLabel.getType() == 5) {
                return 20;
            }
            return 13;
        }
        if (TextUtils.equals(str, "share_user_info_card")) {
            return 21;
        }
        if (!TextUtils.equals(str, "homepage_fresh") && !TextUtils.equals(str, "categorized_city_poi") && !TextUtils.equals(str, "poi_page")) {
            if (TextUtils.equals(str, "homepage_follow")) {
                return 25;
            }
            if (TextUtils.equals(str, "livesdk_co_play")) {
                return 71;
            }
            if (relationDynamicLabel != null && relationDynamicLabel.getType() == 5) {
                return 20;
            }
            return 18;
        }
        return 15;
    }
}
