package X;

import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.model.response.ReplyData;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dMm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051730dMm {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(List list, Comment comment, Long l) {
        Long groupId;
        Long id;
        ReplyData replyData;
        if (list == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1051720dMl c1051720dMl = (C1051720dMl) it.next();
            if (comment == null || (groupId = comment.getGroupId()) == null) {
                groupId = l;
            }
            PromotionProductCommentDTO promotionProductCommentDTO = c1051720dMl.LIZ;
            if (promotionProductCommentDTO != null) {
                id = promotionProductCommentDTO.getId();
            } else {
                id = null;
            }
            if (Intrinsics.areEqual(id, groupId)) {
                PromotionProductCommentDTO promotionProductCommentDTO2 = c1051720dMl.LIZ;
                if (promotionProductCommentDTO2 != null && (replyData = promotionProductCommentDTO2.getReplyData()) != null) {
                    return replyData.getCanReply();
                }
                return true;
            }
        }
        return true;
    }
}
