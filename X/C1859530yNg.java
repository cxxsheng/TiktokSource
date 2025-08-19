package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMReadSwitchReqExp;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.IMOnceViewMsgHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yNg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859530yNg {
    public final FragmentActivity LIZ;
    public final RipsSessionListMsgReadStateViewModel LIZIZ;

    public C1859530yNg(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        RipsSessionListMsgReadStateViewModel ripsSessionListMsgReadStateViewModelYk1 = RipsSessionListMsgReadStateViewModel.Yk1(activity);
        Intrinsics.checkNotNullExpressionValue(ripsSessionListMsgReadStateViewModelYk1, "get(...)");
        this.LIZIZ = ripsSessionListMsgReadStateViewModelYk1;
    }

    public final int LIZ(Conversation conversation) {
        Message lastMessage = conversation.getLastMessage();
        if (lastMessage != null && C539450Kyy.LIZLLL(lastMessage)) {
            return IMOnceViewMsgHelper.LIZLLL(lastMessage);
        }
        RipsSessionListMsgReadStateViewModel ripsSessionListMsgReadStateViewModel = this.LIZIZ;
        String conversationId = conversation.getConversationId();
        if (conversationId == null) {
            ripsSessionListMsgReadStateViewModel.getClass();
            return 0;
        }
        C1859560yNj c1859560yNj = ripsSessionListMsgReadStateViewModel.b.get(conversationId);
        if (c1859560yNj == null) {
            return 0;
        }
        return c1859560yNj.LIZ;
    }

    public final boolean LIZJ(Conversation conversation, IMBaseSession.Status status) {
        if (conversation.isGroupChat()) {
            Message lastMessage = conversation.getLastMessage();
            if (lastMessage != null && C539450Kyy.LIZLLL(lastMessage)) {
                if ((ConversationExtKt.LLJI(conversation) && conversation.getUnreadCount() > 1) || IMOnceViewMsgHelper.LIZLLL(lastMessage) == 0) {
                    return true;
                }
                return false;
            }
            if ((ConversationExtKt.LLJI(conversation) && conversation.getUnreadCount() > 1) || status == IMBaseSession.Status.SUCCESS) {
                return true;
            }
            if (status == IMBaseSession.Status.HAS_READ && LIZ(conversation) == 0) {
                return true;
            }
            return false;
        }
        if (IMReadSwitchReqExp.LIZ()) {
            Message lastMessage2 = conversation.getLastMessage();
            if (lastMessage2 != null && C539450Kyy.LIZLLL(lastMessage2)) {
                if (IMOnceViewMsgHelper.LIZLLL(lastMessage2) == 0) {
                    return true;
                }
                return false;
            }
            if (status == IMBaseSession.Status.SUCCESS) {
                return true;
            }
            return false;
        }
        if (status == IMBaseSession.Status.SUCCESS) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055 A[PHI: r5 r6 r10 r12
      0x0055: PHI (r5v8 boolean) = (r5v0 boolean), (r5v9 boolean) binds: [B:53:0x00e1, B:23:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r6v10 boolean) = (r6v1 boolean), (r6v11 boolean) binds: [B:53:0x00e1, B:23:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r10v8 boolean) = (r10v2 boolean), (r10v9 boolean) binds: [B:53:0x00e1, B:23:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r12v19 boolean) = (r12v3 boolean), (r12v20 boolean) binds: [B:53:0x00e1, B:23:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d6 A[PHI: r12
      0x00d6: PHI (r12v1 boolean) = (r12v0 boolean), (r12v22 boolean), (r12v22 boolean) binds: [B:44:0x00d2, B:10:0x0021, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00db A[PHI: r10 r12
      0x00db: PHI (r10v1 boolean) = (r10v0 boolean), (r10v10 boolean), (r10v10 boolean) binds: [B:47:0x00d7, B:15:0x0034, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x00db: PHI (r12v2 boolean) = (r12v1 boolean), (r12v21 boolean), (r12v21 boolean) binds: [B:47:0x00d7, B:15:0x0034, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e0 A[PHI: r6 r10 r12
      0x00e0: PHI (r6v1 boolean) = (r6v0 boolean), (r6v11 boolean), (r6v11 boolean) binds: [B:50:0x00dc, B:20:0x0047, B:22:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x00e0: PHI (r10v2 boolean) = (r10v1 boolean), (r10v9 boolean), (r10v9 boolean) binds: [B:50:0x00dc, B:20:0x0047, B:22:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x00e0: PHI (r12v3 boolean) = (r12v2 boolean), (r12v20 boolean), (r12v20 boolean) binds: [B:50:0x00dc, B:20:0x0047, B:22:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e5 A[PHI: r5 r6 r10 r12
      0x00e5: PHI (r5v1 boolean) = (r5v0 boolean), (r5v8 boolean), (r5v8 boolean) binds: [B:53:0x00e1, B:25:0x0059, B:27:0x0064] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r6v2 boolean) = (r6v1 boolean), (r6v10 boolean), (r6v10 boolean) binds: [B:53:0x00e1, B:25:0x0059, B:27:0x0064] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r10v3 boolean) = (r10v2 boolean), (r10v8 boolean), (r10v8 boolean) binds: [B:53:0x00e1, B:25:0x0059, B:27:0x0064] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r12v4 boolean) = (r12v3 boolean), (r12v19 boolean), (r12v19 boolean) binds: [B:53:0x00e1, B:25:0x0059, B:27:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ea A[PHI: r4 r5 r6 r10 r12
      0x00ea: PHI (r4v1 boolean) = (r4v0 boolean), (r4v5 boolean), (r4v5 boolean) binds: [B:56:0x00e6, B:30:0x006b, B:32:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r5v2 boolean) = (r5v1 boolean), (r5v7 boolean), (r5v7 boolean) binds: [B:56:0x00e6, B:30:0x006b, B:32:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r6v3 boolean) = (r6v2 boolean), (r6v9 boolean), (r6v9 boolean) binds: [B:56:0x00e6, B:30:0x006b, B:32:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r10v4 boolean) = (r10v3 boolean), (r10v7 boolean), (r10v7 boolean) binds: [B:56:0x00e6, B:30:0x006b, B:32:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r12v5 boolean) = (r12v4 boolean), (r12v18 boolean), (r12v18 boolean) binds: [B:56:0x00e6, B:30:0x006b, B:32:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0158 A[PHI: r2
      0x0158: PHI (r2v13 boolean) = (r2v12 boolean), (r2v19 boolean), (r2v19 boolean) binds: [B:82:0x0155, B:66:0x0105, B:68:0x0111] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x018a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1860780yPh LIZIZ(com.bytedance.im.core.model.Conversation r18, X.C1859540yNh r19) {
        /*
            Method dump skipped, instructions count: 1061
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1859530yNg.LIZIZ(com.bytedance.im.core.model.Conversation, X.0yNh):X.0yPh");
    }
}
