package X;

import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dSC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055090dSC {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(CommentColorMode originalColorMode) {
        Intrinsics.checkNotNullParameter(originalColorMode, "originalColorMode");
        int commentFollowThemeType = SettingServiceImpl.LIZ().getCommentFollowThemeType();
        boolean zIsNightMode = TiktokSkinHelper.isNightMode();
        boolean zLIZIZ = C846410X2e.LIZIZ(originalColorMode);
        if (zIsNightMode || zLIZIZ) {
            if (!zIsNightMode) {
                return true;
            }
            if (!zLIZIZ) {
                if (commentFollowThemeType == 1) {
                    return true;
                }
            } else if (commentFollowThemeType != 1) {
                return true;
            }
        }
        return false;
    }
}
