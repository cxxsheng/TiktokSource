package X;

import com.bytedance.android.ec.model.response.PromotionProductCommentPhotoDTO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Ts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20568515Ts {
    public static final String LIZIZ(CommentNodeVO commentNodeVO) {
        Object next;
        Intrinsics.checkNotNullParameter(commentNodeVO, "<this>");
        List<C359090Dvk> tagsInfo = commentNodeVO.getTagsInfo();
        if (tagsInfo != null) {
            Iterator<T> it = tagsInfo.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C359090Dvk) next).LIZ, "2")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C359090Dvk c359090Dvk = (C359090Dvk) next;
            if (c359090Dvk != null) {
                return String.valueOf(c359090Dvk.LIZIZ);
            }
            return "";
        }
        return "";
    }

    public static final C15UZ LIZ(CommentNodeVO commentNodeVO, int i, int i2, int i3, String commentSwitchType, CommentNodeVO commentNodeVO2) {
        int size;
        int size2;
        Intrinsics.checkNotNullParameter(commentNodeVO, "<this>");
        Intrinsics.checkNotNullParameter(commentSwitchType, "commentSwitchType");
        Intrinsics.checkNotNullParameter(commentNodeVO2, "commentNodeVO");
        List<PromotionVideoInfo> videoInfo = commentNodeVO.getVideoInfo();
        if (videoInfo != null) {
            size = videoInfo.size();
        } else {
            size = 0;
        }
        List<PromotionProductCommentPhotoDTO> imagesInfos = commentNodeVO.getImagesInfos();
        if (imagesInfos != null) {
            size2 = imagesInfos.size();
        } else {
            size2 = 0;
        }
        return new C15UZ(i, i3, size, size2, commentSwitchType, String.valueOf(commentNodeVO.getId()), LIZIZ(commentNodeVO), i2, commentNodeVO2);
    }
}
