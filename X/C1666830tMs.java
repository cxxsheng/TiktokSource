package X;

import android.content.Context;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.reply.comment.ConsumeCommentStickerOldView;
import com.ss.ugc.aweme.ReplyToCommentStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tMs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1666830tMs extends AbstractC946720adP {
    @Override // X.AbstractC946720adP
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.AbstractC946720adP
    public final boolean LIZJ() {
        ReplyToCommentStruct replyToCommentStruct;
        String str;
        InteractStickerStruct interactStickerStruct = this.LIZ;
        if (interactStickerStruct == null || (replyToCommentStruct = interactStickerStruct.replyToComment) == null || (str = replyToCommentStruct.commentText) == null || str.length() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC946720adP
    public final InterfaceC1665500tKj LIZIZ(Context context) {
        InterfaceC1665500tKj c1680470tis;
        ReplyToCommentStruct replyToCommentStruct;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        InteractStickerStruct interactStickerStruct = this.LIZ;
        if (interactStickerStruct != null && (replyToCommentStruct = interactStickerStruct.replyToComment) != null && (i = replyToCommentStruct.type) != 0) {
            if (i != 1) {
                c1680470tis = new ConsumeCommentStickerOldView(context);
            } else {
                c1680470tis = new C1668610tPk(context);
            }
        } else {
            c1680470tis = new C1680470tis(context);
        }
        this.LIZJ = c1680470tis;
        return c1680470tis;
    }
}
