package X;

import com.ss.android.ugc.aweme.emoji.model.UserXEmojiIcon;
import com.ss.android.ugc.aweme.emoji.model.XEmoji;
import com.ss.android.ugc.aweme.emoji.model.XEmojiRawData;
import com.ss.android.ugc.aweme.emoji.xemoji.model.XEmojiResponse;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vJX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741640vJX {
    public static final void LIZ(XEmoji xEmoji) {
        String animateType = xEmoji.getAnimateType();
        if (animateType == null || animateType.length() == 0) {
            xEmoji.setAnimateType("gif");
        }
        if (xEmoji.getWidth() <= 0) {
            xEmoji.setWidth(235);
        }
        if (xEmoji.getHeight() <= 0) {
            xEmoji.setHeight(235);
        }
        if (xEmoji.getStickerType() == 0) {
            xEmoji.setStickerType(11);
        }
        xEmoji.setStaticType(xEmoji.getAnimateType());
        xEmoji.setStaticUrl(xEmoji.getAnimateUrl());
    }

    public static final XEmojiRawData LIZIZ(XEmojiResponse xEmojiResponse) {
        Intrinsics.checkNotNullParameter(xEmojiResponse, "<this>");
        List<XEmoji> listLJJLIIIJLJLI = xEmojiResponse.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI != null) {
            Iterator<T> it = listLJJLIIIJLJLI.iterator();
            while (it.hasNext()) {
                LIZ((XEmoji) it.next());
            }
        } else {
            listLJJLIIIJLJLI = null;
        }
        UserXEmojiIcon userXEmojiIconLJJLJ = xEmojiResponse.LJJLJ();
        long jLJJLJLI = xEmojiResponse.LJJLJLI();
        List<XEmoji> listLJJLIIIJLLLLLLLZ = xEmojiResponse.LJJLIIIJLLLLLLLZ();
        if (listLJJLIIIJLLLLLLLZ != null) {
            Iterator<T> it2 = listLJJLIIIJLLLLLLLZ.iterator();
            while (it2.hasNext()) {
                LIZ((XEmoji) it2.next());
            }
        } else {
            listLJJLIIIJLLLLLLLZ = null;
        }
        return new XEmojiRawData(listLJJLIIIJLJLI, userXEmojiIconLJJLJ, jLJJLJLI, listLJJLIIIJLLLLLLLZ);
    }
}
