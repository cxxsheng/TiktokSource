package X;

import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.profile.model.ProfileTabItem;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.10Sw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19292310Sw {
    public static String LIZIZ(int i) {
        switch (i) {
            case 0:
                return "output";
            case 1:
                return "trends";
            case 2:
                return "like";
            case 3:
            case 15:
                return "music";
            case 4:
                return "prop";
            case 5:
                return "homepage";
            case 6:
            case 11:
            case 12:
            case 18:
            case 19:
            case 21:
            case MotionEventCompat.AXIS_GAS /* 22 */:
            case 26:
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
            case 28:
            case 31:
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
            default:
                return "";
            case 7:
                return "brand_tab";
            case 8:
                return "recommend";
            case 9:
                return "content_aggregation";
            case 10:
                return "privacy_album";
            case 13:
                return "device_album";
            case 14:
                return "vs_show";
            case 16:
                return "collection";
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return "playlet_tab";
            case 20:
                return "template";
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return "compilation";
            case 24:
                return "close_friends_moment";
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return "collects";
            case 29:
                return "service_tab";
            case 30:
                return "lvideo";
            case 32:
                return "live_tab";
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return "familiar_recommend_tab";
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                C1D09.LIZIZ.LIZ().LIZIZ();
                return "story";
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return "entertainment";
        }
    }

    public static ProfileTabItem LIZ(int i, User user) {
        if (user != null && user.getProfileTabInfoStruct() != null && user.getProfileTabInfoStruct().getProfileTabList() != null) {
            for (ProfileTabItem profileTabItem : user.getProfileTabInfoStruct().getProfileTabList()) {
                if (profileTabItem.getId() == i) {
                    return profileTabItem;
                }
            }
            return null;
        }
        return null;
    }

    public static String LIZJ(int i, User user) {
        if (user != null && user.getProfileTabInfoStruct() != null && user.getProfileTabInfoStruct().getProfileTabList() != null) {
            for (ProfileTabItem profileTabItem : user.getProfileTabInfoStruct().getProfileTabList()) {
                if (profileTabItem.getId() == i && !TextUtils.isEmpty(profileTabItem.getNameEn())) {
                    return profileTabItem.getNameEn();
                }
            }
        }
        return LIZIZ(i);
    }
}
