package X;

import com.bytedance.android.livesdk.message.model.LinkMicAdventureScoreMessage__ProtoDecoder;

/* renamed from: X.09ZA, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09ZA {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicAdventureScoreMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.LinkMicAdventureScoreMessage LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.LinkMicAdventureScoreMessage r2 = new com.bytedance.android.livesdk.message.model.LinkMicAdventureScoreMessage
            r2.<init>()
            X.09ZA r0 = com.bytedance.android.livesdk.message.model.LinkMicAdventureScoreMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicAdventureScoreMessage__ProtoDecoder.meta_pair_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L30
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L1d:
            r2.pairList = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicAdventureScoreMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        L2f:
            return r2
        L30:
            java.util.List<com.bytedance.android.livesdk.chatroom.model.interact.AdventurePairInfo> r0 = r2.pairList
            if (r0 != 0) goto L1f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C09ZA.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.LinkMicAdventureScoreMessage");
    }
}
