package X;

import Y.AConsumerS100S0100000_13;
import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgUIOptExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImCommentShareSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AwemeFilter;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContentKt;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MPX, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MPX extends AbsMessageCardRequestHandler {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final C20453214tr LJIIJJI() {
        C20453214tr c20453214tr = new C20453214tr();
        c20453214tr.LJI(105);
        c20453214tr.LJII(1);
        c20453214tr.LJIIIIZZ(300);
        c20453214tr.LJIIJ(0);
        return c20453214tr;
    }

    public static boolean LJIILLIIL(Message message) {
        if (!ImRefMsgUIOptExp.LIZ() || message.getMsgType() != 167) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final boolean LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!LJIJ(message) && !LJIIZILJ(message) && !LJIILLIIL(message)) {
            return false;
        }
        return true;
    }

    public static boolean LJIIZILJ(Message message) {
        if (ImRefMsgUIOptExp.LIZ() && message.getReferenceInfo() != null) {
            C576700Mcr.LIZ.getClass();
            RefMsgHint refMsgHintLJI = C576700Mcr.LJI(message);
            if (refMsgHintLJI != null && (refMsgHintLJI.getRefMsgType() == 105 || refMsgHintLJI.getRefMsgType() == 167)) {
                return true;
            }
        }
        return false;
    }

    public static boolean LJIJ(Message message) {
        CommentShareContent commentShareContent;
        if (message.getMsgType() != 105 || !((Boolean) ImCommentShareSetting.LIZIZ.getValue()).booleanValue()) {
            return false;
        }
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (!(baseContentLIZ instanceof CommentShareContent) || (commentShareContent = (CommentShareContent) baseContentLIZ) == null || !CommentShareContentKt.isNewCommentShareType(commentShareContent)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final String LJFF(Message message) {
        CommentShareContent commentShareContent;
        String commentId;
        Intrinsics.checkNotNullParameter(message, "message");
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (!(baseContentLIZ instanceof CommentShareContent) || (commentShareContent = (CommentShareContent) baseContentLIZ) == null || (commentId = commentShareContent.getCommentId()) == null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return commentId;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021 A[PHI: r1
      0x0021: PHI (r1v20 java.lang.String) = (r1v18 java.lang.String), (r1v21 java.lang.String) binds: [B:12:0x001f, B:10:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004a A[PHI: r1
      0x004a: PHI (r1v15 java.lang.String) = (r1v13 java.lang.String), (r1v16 java.lang.String) binds: [B:28:0x0048, B:26:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086 A[PHI: r1
      0x0086: PHI (r1v10 java.lang.String) = (r1v8 java.lang.String), (r1v11 java.lang.String) binds: [B:48:0x0084, B:46:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1 A[PHI: r1
      0x00b1: PHI (r1v5 java.lang.String) = (r1v3 java.lang.String), (r1v6 java.lang.String) binds: [B:64:0x00af, B:62:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LJIILL(com.bytedance.im.core.model.Message r5) {
        /*
            boolean r0 = LJIJ(r5)
            r4 = 0
            java.lang.String r3 = ""
            if (r0 == 0) goto L2c
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = X.C576640Mcl.LIZ(r5)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent
            if (r0 == 0) goto L14
            r4 = r1
            com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent r4 = (com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent) r4
        L14:
            kotlin.Pair r2 = new kotlin.Pair
            if (r4 == 0) goto L1e
            java.lang.String r1 = r4.getCommentId()
            if (r1 != 0) goto L21
        L1e:
            r1 = r3
            if (r4 == 0) goto L28
        L21:
            java.lang.String r0 = r4.getAwemeId()
            if (r0 == 0) goto L28
            r3 = r0
        L28:
            r2.<init>(r1, r3)
            return r2
        L2c:
            boolean r0 = LJIILLIIL(r5)
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = X.C576640Mcl.LIZ(r5)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.CommentPageReplyContent
            if (r0 == 0) goto L3d
            r4 = r1
            com.ss.android.ugc.aweme.im.sdk.chat.model.CommentPageReplyContent r4 = (com.ss.android.ugc.aweme.im.sdk.chat.model.CommentPageReplyContent) r4
        L3d:
            kotlin.Pair r2 = new kotlin.Pair
            if (r4 == 0) goto L47
            java.lang.String r1 = r4.getCommentId()
            if (r1 != 0) goto L4a
        L47:
            r1 = r3
            if (r4 == 0) goto L51
        L4a:
            java.lang.String r0 = r4.getAwemeId()
            if (r0 == 0) goto L51
            r3 = r0
        L51:
            r2.<init>(r1, r3)
            return r2
        L55:
            boolean r0 = LJIIZILJ(r5)
            if (r0 == 0) goto Lbc
            X.0Mcr r0 = X.C576700Mcr.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r2 = X.C576700Mcr.LJI(r5)
            if (r2 == 0) goto Lbc
            int r1 = r2.getRefMsgType()
            r0 = 105(0x69, float:1.47E-43)
            if (r1 != r0) goto L91
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = r2.getRefMsgContent()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent
            if (r0 == 0) goto L77
            r4 = r1
        L77:
            com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent r4 = (com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent) r4
            kotlin.Pair r2 = new kotlin.Pair
            if (r4 == 0) goto L83
            java.lang.String r1 = r4.getCommentId()
            if (r1 != 0) goto L86
        L83:
            r1 = r3
            if (r4 == 0) goto L8d
        L86:
            java.lang.String r0 = r4.getAwemeId()
            if (r0 == 0) goto L8d
            r3 = r0
        L8d:
            r2.<init>(r1, r3)
            return r2
        L91:
            int r1 = r2.getRefMsgType()
            r0 = 167(0xa7, float:2.34E-43)
            if (r1 != r0) goto Lbc
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = r2.getRefMsgContent()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.CommentPageReplyContent
            if (r0 == 0) goto La2
            r4 = r1
        La2:
            com.ss.android.ugc.aweme.im.sdk.chat.model.CommentPageReplyContent r4 = (com.ss.android.ugc.aweme.im.sdk.chat.model.CommentPageReplyContent) r4
            kotlin.Pair r2 = new kotlin.Pair
            if (r4 == 0) goto Lae
            java.lang.String r1 = r4.getCommentId()
            if (r1 != 0) goto Lb1
        Lae:
            r1 = r3
            if (r4 == 0) goto Lb8
        Lb1:
            java.lang.String r0 = r4.getAwemeId()
            if (r0 == 0) goto Lb8
            r3 = r0
        Lb8:
            r2.<init>(r1, r3)
            return r2
        Lbc:
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r3, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MPX.LJIILL(com.bytedance.im.core.model.Message):kotlin.Pair");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final List<Disposable> LJIIL(List<Message> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Long lValueOf = 0L;
        for (Message message : messages) {
            lValueOf = Long.valueOf(message.getConversationShortId());
            Pair pairLJIILL = LJIILL(message);
            Object first = pairLJIILL.getFirst();
            Intrinsics.checkNotNullExpressionValue(first, "component1(...)");
            String str = (String) first;
            Object second = pairLJIILL.getSecond();
            Intrinsics.checkNotNullExpressionValue(second, "component2(...)");
            String str2 = (String) second;
            if (!TextUtils.isEmpty(str2)) {
                Intrinsics.checkNotNull(str2);
                linkedHashSet.add(str2);
            }
            if (!TextUtils.isEmpty(str)) {
                Intrinsics.checkNotNull(str);
                linkedHashSet2.add(str);
            }
        }
        lValueOf.longValue();
        Disposable disposableSubscribe = ChatRoomApiUtil.LIZJ(lValueOf.longValue(), CollectionsKt___CollectionsKt.toList(linkedHashSet2)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS486S0200000_13(this, (C0MPX) messages, (List<Message>) 47), 40), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 209), 40));
        if (disposableSubscribe != null) {
            arrayList.add(disposableSubscribe);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final void LJIILIIL(Message message, Object obj) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (LJIJ(message)) {
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            if ((baseContentLIZ instanceof CommentShareContent) && baseContentLIZ != null) {
                LJIJI(message, obj);
                LJIJJ(message, obj);
                return;
            }
            return;
        }
        if (!LJIIZILJ(message) && !LJIILLIIL(message)) {
            return;
        }
        LJIJI(message, obj);
        LJIJJ(message, obj);
    }

    public static void LJIJI(Message message, Object obj) {
        String str;
        if (obj == null) {
            return;
        }
        if (!(obj instanceof Aweme) && !(obj instanceof AwemeFilter)) {
            return;
        }
        C1732790v5G.LIZ.getClass();
        int iLIZ = C1732790v5G.LIZ(obj);
        Map<String, String> localExt = message.getLocalExt();
        if (localExt != null) {
            str = localExt.get("l:aweme_state");
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str) || !Intrinsics.areEqual(String.valueOf(iLIZ), str)) {
            Map<String, String> localExt2 = message.getLocalExt();
            if (localExt2 != null) {
                localExt2.put("l:aweme_state", String.valueOf(iLIZ));
            }
            UpdateMessageParam.LJIIIIZZ.getClass();
            C1745320vPT.LIZ().LJIILJJIL(message, null, UpdateMessageParam.LJIIJJI);
        }
    }

    public final void LJIJJ(Message message, Object obj) {
        String str;
        if (obj instanceof C0MPZ) {
            Map<String, String> localExt = message.getLocalExt();
            if (localExt != null) {
                str = localExt.get("comment_valid_key");
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                C0MPZ c0mpz = (C0MPZ) obj;
                if (c0mpz.LIZIZ() == null || Intrinsics.areEqual(String.valueOf(c0mpz.LIZIZ()), str)) {
                    return;
                }
            }
            Map<String, String> localExt2 = message.getLocalExt();
            if (localExt2 != null) {
                localExt2.put("comment_valid_key", String.valueOf(((C0MPZ) obj).LIZIZ()));
            }
            UpdateMessageParam.LJIIIIZZ.getClass();
            C1745320vPT.LIZ().LJIILJJIL(message, null, UpdateMessageParam.LJIIJJI);
        }
    }
}
