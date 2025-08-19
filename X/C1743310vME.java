package X;

import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiRawData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vME, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743310vME {
    public static final CloneXEmojiRawData LIZ(CloneXEmojiRawData cloneXEmojiRawData) {
        Intrinsics.checkNotNullParameter(cloneXEmojiRawData, "<this>");
        return new CloneXEmojiRawData(cloneXEmojiRawData.getAllXEmojis(), cloneXEmojiRawData.getETag(), cloneXEmojiRawData.getIconUrl(), cloneXEmojiRawData.getTotalCount(), cloneXEmojiRawData.getAvatarVersion());
    }
}
