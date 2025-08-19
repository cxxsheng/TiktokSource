package X;

import com.bytedance.android.livesdk.message.model.AvatarMessage__ProtoDecoder;

/* renamed from: X.09cL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2451409cL {
    public static InterfaceC21248117ym LIZIZ() {
        return AvatarMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2451509cM LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.09cM r2 = new X.09cM
            r2.<init>()
            X.09cL r0 = com.bytedance.android.livesdk.message.model.AvatarMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AvatarMessage__ProtoDecoder.meta_cmd
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.a = r0
        L23:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AvatarMessage__ProtoDecoder.meta_payload
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            byte[] r0 = (byte[]) r0
            r2.b = r0
        L33:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AvatarMessage__ProtoDecoder.meta_context
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L54
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L41:
            r2.c = r0
        L43:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AvatarMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L53
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        L53:
            return r2
        L54:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.c
            if (r0 != 0) goto L43
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2451409cL.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.09cM");
    }
}
