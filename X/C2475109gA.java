package X;

import com.bytedance.android.livesdk.message.model.AIAutoReplyMessage__ProtoDecoder;

/* renamed from: X.09gA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2475109gA {
    public static InterfaceC21248117ym LIZIZ() {
        return AIAutoReplyMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2475209gB LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.09gB r2 = new X.09gB
            r2.<init>()
            X.09gA r0 = com.bytedance.android.livesdk.message.model.AIAutoReplyMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AIAutoReplyMessage__ProtoDecoder.meta_reply_msg_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.a = r0
        L23:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AIAutoReplyMessage__ProtoDecoder.meta_reply_content
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.b = r0
        L33:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AIAutoReplyMessage__ProtoDecoder.meta_schema
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L43
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.c = r0
        L43:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AIAutoReplyMessage__ProtoDecoder.meta_public_area_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L53
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.PublicAreaCommon r0 = (com.bytedance.android.livesdkapi.message.PublicAreaCommon) r0
            r2.d = r0
        L53:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AIAutoReplyMessage__ProtoDecoder.meta_tag
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L74
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L61:
            r2.e = r0
        L63:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AIAutoReplyMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L73
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        L73:
            return r2
        L74:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.e
            if (r0 != 0) goto L63
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L61
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2475109gA.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.09gB");
    }
}
