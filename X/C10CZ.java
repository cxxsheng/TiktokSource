package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.profile.model.AvatarDecoration;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.10CZ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10CZ {
    @JvmStatic
    public static void LIZJ(Context context, String str) {
        if (context != null && str != null && str.length() != 0) {
            SmartRouter.buildRoute(C1280360jJX.LIZIZ(context), str).open();
        }
    }

    public static String LIZ(User user, String str, String str2) {
        AvatarDecoration avatarDecoration;
        String uid;
        String secUid;
        String string;
        String str3;
        if (str != null && str.length() != 0) {
            String uid2 = null;
            if (user != null) {
                avatarDecoration = user.getAvatarDecoration();
            } else {
                avatarDecoration = null;
            }
            User userLIZJ = C10W6.LIZJ();
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            if (userLIZJ != null) {
                uid2 = userLIZJ.getUid();
            }
            String str4 = "";
            if (uid2 == null) {
                uid2 = "";
            }
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("author_id", uid2);
            if (user == null || (uid = user.getUid()) == null) {
                uid = "";
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("target_id", uid);
            if (user == null || (secUid = user.getSecUid()) == null) {
                secUid = "";
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("target_sec_uid", secUid).appendQueryParameter("enter_from", str2);
            if (avatarDecoration == null || (string = Long.valueOf(avatarDecoration.getId()).toString()) == null) {
                string = "";
            }
            Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("decoration_id", string);
            if (avatarDecoration != null && (str3 = avatarDecoration.configId) != null) {
                str4 = str3;
            }
            return builderAppendQueryParameter4.appendQueryParameter("activity_id", str4).appendQueryParameter("status_bar_height", String.valueOf(UnitUtils.px2dp(ScreenUtils.getStatusBarHeight()))).build().toString();
        }
        return str;
    }

    @JvmStatic
    public static void LIZIZ(Context context, User user, String str) {
        AvatarDecoration avatarDecorationLIZJ;
        Integer num;
        AvatarDecoration avatarDecorationLIZJ2;
        double d;
        int fullScreenHeight;
        if (user != null && (avatarDecorationLIZJ = AnonymousClass1086.LIZJ(user)) != null && (num = avatarDecorationLIZJ.btnType) != null) {
            if (num.intValue() == 2) {
                LIZJ(context, avatarDecorationLIZJ.openUrl);
                return;
            }
            if (num == null) {
                return;
            }
            if (num.intValue() == 1) {
                LIZLLL(context, user, avatarDecorationLIZJ.getWebUrl(), str);
                return;
            }
            if (num.intValue() != 3 || user == null || (avatarDecorationLIZJ2 = AnonymousClass1086.LIZJ(user)) == null) {
                return;
            }
            String str2 = avatarDecorationLIZJ2.prepageUrl;
            if (context == null || str2 == null || str2.length() == 0) {
                return;
            }
            Activity activityLIZIZ = C1280360jJX.LIZIZ(context);
            double screenWidth = ScreenUtils.getScreenWidth(context);
            if (avatarDecorationLIZJ2.getPositionType() == 2) {
                if (avatarDecorationLIZJ2.atmosphere == null) {
                    d = 1.2506666666666666d;
                } else {
                    d = 1.2853333333333334d;
                }
            } else if (avatarDecorationLIZJ2.atmosphere != null) {
                d = 1.3333333333333333d;
            } else {
                d = 1.2986666666666666d;
            }
            double d2 = screenWidth * d;
            View viewFindViewById = activityLIZIZ.findViewById(R.id.content);
            if (viewFindViewById != null) {
                fullScreenHeight = viewFindViewById.getHeight();
            } else {
                fullScreenHeight = ScreenUtils.getFullScreenHeight(context);
            }
            C2264041Dcl.LIZIZ.LJII(activityLIZIZ, LIZ(user, str2, str), RangesKt___RangesKt.coerceAtLeast((int) (fullScreenHeight - d2), 0));
        }
    }

    @JvmStatic
    public static void LIZLLL(Context context, User user, String str, String str2) {
        String strLIZ;
        if (context == null || str == null || str.length() == 0 || (strLIZ = LIZ(user, str, str2)) == null) {
            return;
        }
        String string = Uri.parse("aweme://webview/").buildUpon().appendQueryParameter("url", strLIZ).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LIZJ(context, string);
    }
}
