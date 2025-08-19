package X;

import com.bytedance.android.livesdk.message.model.GiftVoteMessage__ProtoDecoder;

/* renamed from: X.09uj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2565409uj {
    public static InterfaceC21248117ym LIZIZ() {
        return GiftVoteMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.GiftVoteMessage LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.GiftVoteMessage r2 = new com.bytedance.android.livesdk.message.model.GiftVoteMessage
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate r0 = r2.getDelegate()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r0.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.09uj r0 = com.bytedance.android.livesdk.message.model.GiftVoteMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.GiftVoteMessage__ProtoDecoder.meta_msg_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L30
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.mMsgType = r0
        L30:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.GiftVoteMessage__ProtoDecoder.meta_vote_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L44
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.mVoteId = r0
        L44:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.GiftVoteMessage__ProtoDecoder.meta_results
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb1
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L52:
            r2.mResults = r0
        L54:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.GiftVoteMessage__ProtoDecoder.meta_finish_time
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L68
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.mFinishTime = r0
        L68:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.GiftVoteMessage__ProtoDecoder.meta_current_time
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.mCurrentTime = r0
        L7c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.GiftVoteMessage__ProtoDecoder.meta_vote_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L90
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.mVoteType = r0
        L90:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.GiftVoteMessage__ProtoDecoder.meta_extra
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La0
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.mExtra = r0
        La0:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.GiftVoteMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb0
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        Lb0:
            return r2
        Lb1:
            java.util.List<com.bytedance.android.live.profit.vote.IGiftVoteResult> r0 = r2.mResults
            if (r0 != 0) goto L54
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2565409uj.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.GiftVoteMessage");
    }
}
