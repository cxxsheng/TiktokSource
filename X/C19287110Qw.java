package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.profile.model.LongVideoStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Qw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19287110Qw {
    @JvmStatic
    public static final String LIZIZ(User user) {
        LongVideoStruct longVideoStruct;
        int i;
        if (user == null || (longVideoStruct = user.getLongVideoStruct()) == null || (i = longVideoStruct.account_type) == 0) {
            return LiveAudienceAvatarConfig.DEFAULT;
        }
        if (i != 1) {
            if (i != 2) {
                return "";
            }
            return "group";
        }
        return "ip";
    }

    @JvmStatic
    public static final boolean LIZJ(User user, boolean z) {
        if (user == null || user.getLongVideoStruct() == null) {
            return true;
        }
        if (!z) {
            if (C10W6.LJIJJ(user) || C19295010Tx.LJJIJ(user)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZ(Uri.Builder builder, String str, String str2) {
        if (StringUtilsKt.isNonNullOrEmpty(str2)) {
            builder.appendQueryParameter(str, str2);
        }
    }

    @JvmStatic
    public static final String LIZLLL(String str, String str2, String str3, String str4, String str5, boolean z) {
        String str6;
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
            LIZ(builderBuildUpon, "uid", str2);
            LIZ(builderBuildUpon, "author_id", str2);
            if (z) {
                str6 = "personal_homepage";
            } else {
                str6 = "others_homepage";
            }
            LIZ(builderBuildUpon, "enter_from", str6);
            LIZ(builderBuildUpon, "previous_page", str3);
            LIZ(builderBuildUpon, "homepage_type", str4);
            LIZ(builderBuildUpon, "profile_type", String.valueOf(str5));
            return builderBuildUpon.build().toString();
        }
        return str;
    }
}
