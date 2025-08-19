package X;

import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.ReplyToCommentStruct;

/* renamed from: X.0tMt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1666840tMt extends AbstractC946720adP {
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

    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0086  */
    @Override // X.AbstractC946720adP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1665500tKj LIZIZ(final android.content.Context r5) {
        /*
            r4 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.utils.GsonProvider r0 = com.ss.android.ugc.aweme.utils.GsonHolder.LIZIZ()
            com.google.gson.Gson r2 = r0.getGson()
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r4.LIZ
            if (r0 == 0) goto L15
            java.lang.String r1 = r0.stickerConfig
            if (r1 != 0) goto L17
        L15:
            java.lang.String r1 = ""
        L17:
            java.lang.Class<com.ss.android.ugc.aweme.sticker.common.comment.NativeSticker> r0 = com.ss.android.ugc.aweme.sticker.common.comment.NativeSticker.class
            java.lang.Object r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r2, r1, r0)
            com.ss.android.ugc.aweme.sticker.common.comment.NativeSticker r0 = (com.ss.android.ugc.aweme.sticker.common.comment.NativeSticker) r0
            if (r0 != 0) goto L26
            com.ss.android.ugc.aweme.sticker.common.comment.NativeSticker r0 = new com.ss.android.ugc.aweme.sticker.common.comment.NativeSticker
            r0.<init>()
        L26:
            boolean r0 = r0.is_Native()
            r3 = 1
            r2 = 2
            if (r0 == 0) goto L5e
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r4.LIZ
            if (r0 == 0) goto L58
            com.ss.ugc.aweme.ReplyToCommentStruct r0 = r0.replyToComment
            if (r0 == 0) goto L58
            int r0 = r0.type
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto L58
            int r0 = r1.intValue()
            if (r0 != r2) goto L4c
            X.0tis r0 = new X.0tis
            r0.<init>(r5)
        L49:
            r4.LIZJ = r0
            return r0
        L4c:
            int r0 = r1.intValue()
            if (r0 != r3) goto L58
            X.0tPk r0 = new X.0tPk
            r0.<init>(r5)
            goto L49
        L58:
            com.ss.android.ugc.aweme.sticker.reply.comment.ConsumeCommentStickerOldView r0 = new com.ss.android.ugc.aweme.sticker.reply.comment.ConsumeCommentStickerOldView
            r0.<init>(r5)
            goto L49
        L5e:
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r4.LIZ
            if (r0 == 0) goto L86
            com.ss.ugc.aweme.ReplyToCommentStruct r0 = r0.replyToComment
            if (r0 == 0) goto L86
            int r0 = r0.type
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto L86
            int r0 = r1.intValue()
            if (r0 != r2) goto L7a
            X.0tis r0 = new X.0tis
            r0.<init>(r5)
            goto L49
        L7a:
            int r0 = r1.intValue()
            if (r0 != r3) goto L86
            X.0tPk r0 = new X.0tPk
            r0.<init>(r5)
            goto L49
        L86:
            X.0tMH r0 = new X.0tMH
            r0.<init>(r5)
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1666840tMt.LIZIZ(android.content.Context):X.0tKj");
    }
}
