package X;

import com.bytedance.android.livesdk.message.model.LinkMicHostModifyMessage__ProtoDecoder;

/* renamed from: X.09bH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2444809bH {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicHostModifyMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.LinkMicHostModifyMessage LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.LinkMicHostModifyMessage r2 = new com.bytedance.android.livesdk.message.model.LinkMicHostModifyMessage
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate r0 = r2.getDelegate()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r0.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.09bH r0 = com.bytedance.android.livesdk.message.model.LinkMicHostModifyMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicHostModifyMessage__ProtoDecoder.meta_host_uids
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L57
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L2a:
            r2.userId = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicHostModifyMessage__ProtoDecoder.meta_host_open_ids
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4d
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L3a:
            r2.hostOpenIds = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicHostModifyMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        L4c:
            return r2
        L4d:
            java.util.List<java.lang.String> r0 = r2.hostOpenIds
            if (r0 != 0) goto L3c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L3a
        L57:
            java.util.List<java.lang.Long> r0 = r2.userId
            if (r0 != 0) goto L2c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2444809bH.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.LinkMicHostModifyMessage");
    }
}
