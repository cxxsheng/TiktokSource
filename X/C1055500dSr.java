package X;

import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;

/* renamed from: X.0dSr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055500dSr {
    public static boolean LIZIZ() {
        if (SettingServiceImpl.LIZ().getCommentFollowThemeType() == 1) {
            return true;
        }
        return false;
    }

    public static CommentColorMode LIZ() {
        if (LIZIZ()) {
            if (TiktokSkinHelper.isNightMode()) {
                return CommentColorMode.MODE_DARK;
            }
            return CommentColorMode.MODE_LIGHT;
        }
        return CommentColorMode.MODE_LIGHT;
    }
}
