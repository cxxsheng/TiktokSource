package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vAM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735950vAM {
    public static final boolean LIZIZ(Message message) {
        BaseContent baseContentLIZ;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() != 5 || (baseContentLIZ = C576640Mcl.LIZ(message)) == null || baseContentLIZ.getType() != 507 || !(baseContentLIZ instanceof EmojiContent) || !Emoji.isSpecialEmojiType(((EmojiContent) baseContentLIZ).getSpecialResourceType())) {
            return false;
        }
        return true;
    }

    public static final C1735960vAN LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() != 5) {
            return null;
        }
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (!(baseContentLIZ instanceof EmojiContent)) {
            return null;
        }
        EmojiContent emojiContent = (EmojiContent) baseContentLIZ;
        if (!Emoji.isSpecialEmojiType(emojiContent.getSpecialResourceType())) {
            return null;
        }
        if (TextUtils.isEmpty(emojiContent.getDisplayName()) && emojiContent.getImageId() <= 0) {
            return null;
        }
        if (message.isSelf() && Intrinsics.areEqual(message.getExt().get("a:disable_sender_animation"), "sender")) {
            return null;
        }
        C1735960vAN c1735960vAN = new C1735960vAN();
        String strValueOf = String.valueOf(emojiContent.getImageId());
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        c1735960vAN.LIZ = strValueOf;
        c1735960vAN.LIZIZ = emojiContent.getDisplayName();
        return c1735960vAN;
    }
}
