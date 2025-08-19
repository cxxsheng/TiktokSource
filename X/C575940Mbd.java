package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;

/* renamed from: X.0Mbd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575940Mbd {
    public static EncryptUrlModel LIZIZ(BaseContent baseContent) {
        if (baseContent instanceof StoryPictureContent) {
            return ((StoryPictureContent) baseContent).getOriginUrl();
        }
        if (baseContent instanceof StoryVideoContent) {
            return ((StoryVideoContent) baseContent).getPoster();
        }
        return null;
    }

    public static String LIZ(BaseContent baseContent) {
        if (baseContent instanceof StoryPictureContent) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StoryMediaSireCell");
            sb.append("-picture");
            return StringBuilderCache.release(sb);
        }
        if (!(baseContent instanceof StoryVideoContent)) {
            return "StoryMediaSireCell";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("StoryMediaSireCell");
        sb2.append("-video");
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.InterfaceC576170Mc0 r27, com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r28) {
        /*
            if (r27 == 0) goto Lbf
            com.bytedance.im.core.model.Message r4 = r27.getCurrentMsg()
            if (r4 == 0) goto Lbf
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r16 = r27.getSessionInfo()
            if (r16 != 0) goto Lf
            return
        Lf:
            boolean r3 = r16.isGroupChat()
            java.lang.String r2 = ""
            if (r3 != 0) goto Lbc
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r4.getConversationId()
            com.bytedance.im.core.model.Conversation r0 = r1.LJII(r0)
            if (r0 == 0) goto Lbc
            java.lang.String r12 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJIL(r0)
            if (r12 == 0) goto Lbc
        L2b:
            X.0vX3 r5 = new X.0vX3
            java.lang.String r6 = "chat_video_share_click"
            if (r3 == 0) goto Lb8
            java.lang.String r7 = "group"
        L33:
            java.lang.String r8 = "0"
            java.lang.String r9 = r4.getConversationId()
            java.lang.String r10 = "share_video"
            boolean r11 = r4.isSelf()
            long r0 = r4.getMsgId()
            java.lang.String r13 = java.lang.String.valueOf(r0)
            if (r28 == 0) goto L5c
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = r28.getRefMsgContent()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent
            if (r0 != 0) goto L52
            r1 = 0
        L52:
            com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent) r1
            if (r1 == 0) goto L5c
            java.lang.String r14 = r1.getItemId()
            if (r14 != 0) goto L5d
        L5c:
            r14 = r2
        L5d:
            long r0 = r4.getSender()
            java.lang.String r15 = java.lang.String.valueOf(r0)
            java.lang.String r18 = "0"
            java.lang.Boolean r1 = r4.isGraphicOrVideoSync()
            java.lang.String r0 = "isGraphicOrVideoSync(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r19 = r1.booleanValue()
            com.bytedance.im.core.proto.ReferenceInfo r0 = r4.getReferenceInfo()
            if (r0 == 0) goto Lb6
            java.lang.Long r0 = r0.ref_message_type
            if (r0 == 0) goto Lb6
            long r0 = r0.longValue()
            int r2 = (int) r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
        L87:
            java.lang.String r20 = X.C575930Mbc.LIZJ(r0)
            java.util.Map r1 = r4.getLocalExt()
            java.lang.String r0 = "l:story_mask_url"
            boolean r21 = r1.containsKey(r0)
            java.lang.Integer r22 = X.C575930Mbc.LIZ(r16)
            boolean r0 = X.C575930Mbc.LIZLLL(r4)
            java.lang.Boolean r23 = java.lang.Boolean.valueOf(r0)
            r17 = 0
            long r25 = X.C1732790v5G.LIZJ(r4)
            boolean r27 = X.C1709040uSx.LJIILL(r4)
            r28 = 3145728(0x300000, float:4.408104E-39)
            r24 = r17
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r27, r28)
            X.C1750010vX2.LIZ(r5)
            return
        Lb6:
            r0 = 0
            goto L87
        Lb8:
            java.lang.String r7 = "private"
            goto L33
        Lbc:
            r12 = r2
            goto L2b
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C575940Mbd.LIZJ(X.0Mc0, com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint):void");
    }
}
