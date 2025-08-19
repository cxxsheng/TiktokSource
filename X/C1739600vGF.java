package X;

import android.os.Build;
import android.text.TextUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vGF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739600vGF {
    public static final boolean LJ(Emoji emoji) {
        Intrinsics.checkNotNullParameter(emoji, "<this>");
        return LIZLLL(emoji.getAnimateType());
    }

    public static final boolean LJFF(Emoji emoji) {
        Intrinsics.checkNotNullParameter(emoji, "<this>");
        return LIZLLL(emoji.getStaticType());
    }

    public static final String LIZ(Emoji emoji) {
        Intrinsics.checkNotNullParameter(emoji, "<this>");
        if (emoji.getDisplayNameLangs() != null) {
            HashMap<String, String> displayNameLangs = emoji.getDisplayNameLangs();
            Intrinsics.checkNotNull(displayNameLangs);
            return displayNameLangs.get(Locale.ENGLISH.getLanguage());
        }
        return "";
    }

    public static final boolean LIZLLL(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!Intrinsics.areEqual(lowerCase, "gif")) {
            String lowerCase2 = str.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (!Intrinsics.areEqual(lowerCase2, LiveAudienceAvatarConfig.V2)) {
                return false;
            }
        }
        return true;
    }

    public static final String LIZIZ(Emoji emoji) {
        Locale locale;
        Intrinsics.checkNotNullParameter(emoji, "<this>");
        String language = "";
        if (emoji.getStickerType() == 2) {
            return "";
        }
        String language2 = Locale.ENGLISH.getLanguage();
        if (Build.VERSION.SDK_INT >= 24) {
            locale = PlatformAbility.LIZIZ.getApplication().getApplicationContext().getResources().getConfiguration().getLocales().get(0);
        } else {
            locale = PlatformAbility.LIZIZ.getApplication().getApplicationContext().getResources().getConfiguration().locale;
        }
        if (locale != null) {
            language = locale.getLanguage();
            Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        }
        if (TextUtils.equals(language2, language)) {
            String strLIZ = LIZ(emoji);
            if (!TextUtils.isEmpty(strLIZ)) {
                return strLIZ;
            }
        } else if (TextUtils.isEmpty(emoji.getDisplayName())) {
            return LIZ(emoji);
        }
        return emoji.getDisplayName();
    }

    public static final String LIZJ(Emoji emoji, String currentLanguageName) {
        Intrinsics.checkNotNullParameter(emoji, "<this>");
        Intrinsics.checkNotNullParameter(currentLanguageName, "currentLanguageName");
        if (emoji.getStickerType() == 2) {
            return "";
        }
        if (TextUtils.equals(Locale.ENGLISH.getLanguage(), currentLanguageName)) {
            String strLIZ = LIZ(emoji);
            if (!TextUtils.isEmpty(strLIZ)) {
                return strLIZ;
            }
        } else if (TextUtils.isEmpty(emoji.getDisplayName())) {
            return LIZ(emoji);
        }
        return emoji.getDisplayName();
    }
}
