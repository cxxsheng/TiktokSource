package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXDataState;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiRawData;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiResponse;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXMultiEmojiRawData;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXMultiEmojiResponse;
import com.ss.android.ugc.aweme.emoji.model.CloneXEmoji;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vMA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743270vMA {
    public static final CloneXEmojiRawData LIZIZ(CloneXEmojiResponse cloneXEmojiResponse) {
        List<CloneXEmoji> list;
        Intrinsics.checkNotNullParameter(cloneXEmojiResponse, "<this>");
        List<CloneXEmoji> listLJJLIIIJLJLI = cloneXEmojiResponse.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI != null) {
            Iterator<T> it = listLJJLIIIJLJLI.iterator();
            while (it.hasNext()) {
                LIZ((CloneXEmoji) it.next(), false);
            }
            list = listLJJLIIIJLJLI;
        } else {
            list = null;
        }
        CloneXEmojiRawData cloneXEmojiRawData = new CloneXEmojiRawData(list, cloneXEmojiResponse.LJJLIIJ(), cloneXEmojiResponse.LJJLJ(), Integer.valueOf(cloneXEmojiResponse.getTotalCount()), cloneXEmojiResponse.LJJLIIIJLLLLLLLZ());
        cloneXEmojiRawData.setState(CloneXDataState.NORMAL);
        return cloneXEmojiRawData;
    }

    public static final CloneXMultiEmojiRawData LIZJ(CloneXMultiEmojiResponse cloneXMultiEmojiResponse) {
        List<CloneXEmoji> list;
        Long l;
        Intrinsics.checkNotNullParameter(cloneXMultiEmojiResponse, "<this>");
        List<CloneXEmoji> listLJJLIIIJLJLI = cloneXMultiEmojiResponse.LJJLIIIJLJLI();
        Long l2 = null;
        if (listLJJLIIIJLJLI != null) {
            Iterator<T> it = listLJJLIIIJLJLI.iterator();
            while (it.hasNext()) {
                LIZ((CloneXEmoji) it.next(), true);
            }
            list = listLJJLIIIJLJLI;
        } else {
            list = null;
        }
        String strLJJLIIJ = cloneXMultiEmojiResponse.LJJLIIJ();
        UrlModel urlModelLJJLJ = cloneXMultiEmojiResponse.LJJLJ();
        Long[] lArrLJJLIIIJLLLLLLLZ = cloneXMultiEmojiResponse.LJJLIIIJLLLLLLLZ();
        if (lArrLJJLIIIJLLLLLLLZ != null) {
            l = lArrLJJLIIIJLLLLLLLZ[0];
        } else {
            l = null;
        }
        int totalCount = cloneXMultiEmojiResponse.getTotalCount();
        Long[] lArrLJJLIIIJLLLLLLLZ2 = cloneXMultiEmojiResponse.LJJLIIIJLLLLLLLZ();
        if (lArrLJJLIIIJLLLLLLLZ2 != null) {
            l2 = lArrLJJLIIIJLLLLLLLZ2[1];
        }
        CloneXMultiEmojiRawData cloneXMultiEmojiRawData = new CloneXMultiEmojiRawData(list, strLJJLIIJ, urlModelLJJLJ, Integer.valueOf(totalCount), l, l2);
        cloneXMultiEmojiRawData.setState(CloneXDataState.NORMAL);
        return cloneXMultiEmojiRawData;
    }

    public static final void LIZ(CloneXEmoji cloneXEmoji, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(cloneXEmoji, "<this>");
        String animateType = cloneXEmoji.getAnimateType();
        if (animateType == null || animateType.length() == 0) {
            cloneXEmoji.setAnimateType("gif");
        }
        if (cloneXEmoji.getWidth() <= 0) {
            cloneXEmoji.setWidth(235);
        }
        if (cloneXEmoji.getHeight() <= 0) {
            cloneXEmoji.setHeight(235);
        }
        if (cloneXEmoji.getStickerType() == 0) {
            if (z) {
                i = 16;
            } else {
                i = 15;
            }
            cloneXEmoji.setStickerType(i);
        }
        cloneXEmoji.setStaticType(cloneXEmoji.getStaticType());
        cloneXEmoji.setStaticUrl(cloneXEmoji.getStaticUrl());
        cloneXEmoji.setAnimateUrl(cloneXEmoji.getAnimateUrl());
    }
}
