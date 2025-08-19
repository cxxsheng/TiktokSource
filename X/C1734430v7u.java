package X;

import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v7u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734430v7u {
    public static final Emoji LIZ(EmojiContent emojiContent) {
        Intrinsics.checkNotNullParameter(emojiContent, "<this>");
        Emoji emoji = new Emoji();
        emoji.setId(emojiContent.getImageId());
        emoji.setStickerType(emojiContent.stickerType);
        emoji.setResourcesId(emojiContent.getPackageId());
        emoji.setAnimateType(emojiContent.getImageType());
        emoji.setVersion(emojiContent.getVersion());
        emoji.setAnimateUrl(emojiContent.getUrl());
        emoji.setStaticUrlList(emojiContent.getPotentialStaticUrlList());
        emoji.setWidth(emojiContent.getWidth());
        emoji.setHeight(emojiContent.getHeight());
        emoji.setDisplayName(emojiContent.getDisplayName());
        emoji.setSingleHeyCanId(emojiContent.getEmojiId());
        emoji.setSearchKeyword(emojiContent.searchKeyword);
        emoji.setAuthorId(emojiContent.getAuthorId());
        emoji.setSourceDesc(emojiContent.sourceDesc);
        emoji.setSourceSchema(emojiContent.sourceSchema);
        emoji.setStickerInfoSource(emojiContent.emojiSource);
        return emoji;
    }
}
