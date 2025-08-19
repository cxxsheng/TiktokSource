package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.experiment.CommentMultiImageNoticeSettings;
import com.ss.android.ugc.aweme.socialnotice.utils.emoji.NoticeEmojiImageController;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;

/* renamed from: X.0dl7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066820dl7 {
    public static void LIZ() {
        ((LinkedHashMap) NoticeEmojiImageController.LJIIL).clear();
        AccountProxyService.userService().removeUserChangeListener(NoticeEmojiImageController.LJIILIIL);
    }

    public static Pair LIZIZ(Emoji emoji, List list) {
        if (LIZJ(emoji, null)) {
            emoji = null;
        }
        if (LIZJ(null, list)) {
            list = null;
        }
        return TuplesKt.to(emoji, list);
    }

    public static boolean LIZJ(Emoji emoji, List list) {
        if (emoji != null || (list != null && list.size() == 1)) {
            return true;
        }
        if (((Boolean) CommentMultiImageNoticeSettings.LIZ.getValue()).booleanValue() && list != null && list.size() > 1) {
            return true;
        }
        return false;
    }
}
