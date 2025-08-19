package X;

import android.view.View;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0vFp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739340vFp {
    public static C1739530vG8 LIZ(EmojiChooseParams params, View v, BaseEmoji emoji, int i) {
        Long longOrNull;
        long id;
        boolean z;
        long resourcesId;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Emoji detailEmoji = emoji.getDetailEmoji();
        Intrinsics.checkNotNull(detailEmoji);
        String singleHeyCanId = detailEmoji.getSingleHeyCanId();
        if (singleHeyCanId != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(singleHeyCanId);
        } else {
            longOrNull = null;
        }
        if (emoji.LIZ()) {
            if (longOrNull != null) {
                id = longOrNull.longValue();
            } else {
                Emoji detailEmoji2 = emoji.getDetailEmoji();
                Intrinsics.checkNotNull(detailEmoji2);
                id = detailEmoji2.getId();
            }
        } else {
            id = 0;
        }
        C1739040vFL c1739040vFL = new C1739040vFL();
        if (params.getCallerType() == 0) {
            z = true;
        } else {
            z = false;
        }
        C1739000vFH c1739000vFH = c1739040vFL.LIZ;
        c1739000vFH.LIZIZ = z;
        String enterFrom = "emoji_preview";
        c1739000vFH.LIZ = "emoji_preview";
        EmojiExtParams emojiExtParams = params.extParams;
        if (emojiExtParams != null) {
            c1739040vFL.LIZ.LJFF = emojiExtParams.getAwemeId();
            c1739040vFL.LIZ.LJI = emojiExtParams.getCommentId();
            c1739040vFL.LIZ.LJIIIIZZ = emojiExtParams.getConvId();
            if (ABIMEmojiMobOpt.LIZ()) {
                enterFrom = emojiExtParams.getEnterFrom();
            }
            c1739040vFL.LIZ.LIZ = enterFrom;
            String chatType = emojiExtParams.getChatType();
            C1739000vFH c1739000vFH2 = c1739040vFL.LIZ;
            c1739000vFH2.LJIIJ = chatType;
            c1739000vFH2.LJIILIIL = id;
            c1739000vFH2.LJIILL = "pop_click";
            if (emojiExtParams.getToUserId() != null) {
                Long toUserId = emojiExtParams.getToUserId();
                Intrinsics.checkNotNull(toUserId);
                c1739040vFL.LIZ.LJIIJJI = toUserId.longValue();
            }
        }
        C1739000vFH c1739000vFH3 = c1739040vFL.LIZ;
        if (emoji.LIZ()) {
            Emoji detailEmoji3 = emoji.getDetailEmoji();
            Intrinsics.checkNotNull(detailEmoji3);
            resourcesId = detailEmoji3.getResourcesId();
        } else {
            resourcesId = -1;
        }
        c1739000vFH3.LJIILJJIL = resourcesId;
        C1739530vG8 c1739530vG8 = new C1739530vG8(v, emoji, c1739000vFH3, i);
        c1739530vG8.LJI = params;
        c1739530vG8.LJIIJ = params.lightDarkMode;
        return c1739530vG8;
    }
}
