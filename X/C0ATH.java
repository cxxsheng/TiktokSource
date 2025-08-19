package X;

import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.SecretChatInfo__ProtoDecoder;

/* renamed from: X.0ATH, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ATH {
    public static InterfaceC21248117ym LIZIZ() {
        return SecretChatInfo__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0ATI LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0ATI r2 = new X.0ATI
            r2.<init>()
            X.0ATH r0 = com.bytedance.android.livesdkapi.depend.model.live.roomchannel.SecretChatInfo__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.roomchannel.SecretChatInfo__ProtoDecoder.meta_status
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.LIZJ = r0
        L23:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.roomchannel.SecretChatInfo__ProtoDecoder.meta_user_avatar_thumb_map
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L31:
            r2.LIZLLL = r0
        L33:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.roomchannel.SecretChatInfo__ProtoDecoder.meta_guest_uid
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L47
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.LIZIZ = r0
        L47:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.roomchannel.SecretChatInfo__ProtoDecoder.meta_owner_uid
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.LIZ = r0
        L5b:
            return r2
        L5c:
            java.util.Map<java.lang.Long, com.bytedance.android.live.base.model.ImageModel> r0 = r2.LIZLLL
            if (r0 != 0) goto L33
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ATH.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.0ATI");
    }
}
