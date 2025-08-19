package X;

import com.bytedance.android.livesdk.message.linker.LinkerAnchorStreamSwitchContent__ProtoDecoder;

/* renamed from: X.09fW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2471109fW {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerAnchorStreamSwitchContent__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.linker.LinkerAnchorStreamSwitchContent LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.linker.LinkerAnchorStreamSwitchContent r2 = new com.bytedance.android.livesdk.message.linker.LinkerAnchorStreamSwitchContent
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.09fW r0 = com.bytedance.android.livesdk.message.linker.LinkerAnchorStreamSwitchContent__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.linker.LinkerAnchorStreamSwitchContent__ProtoDecoder.meta_use_backup_stream
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.isUseBackUp = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdk.message.linker.LinkerAnchorStreamSwitchContent__ProtoDecoder.meta_linked_users
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L75
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L3a:
            r2.linkUsers = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdk.message.linker.LinkerAnchorStreamSwitchContent__ProtoDecoder.meta_version
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L50
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.version = r0
        L50:
            X.17zR r1 = com.bytedance.android.livesdk.message.linker.LinkerAnchorStreamSwitchContent__ProtoDecoder.meta_anchor_open_user_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L60
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.anchorOpenUserId = r0
        L60:
            X.17zR r1 = com.bytedance.android.livesdk.message.linker.LinkerAnchorStreamSwitchContent__ProtoDecoder.meta_anchor_user_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L74
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.anchorUserId = r0
        L74:
            return r2
        L75:
            java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser> r0 = r2.linkUsers
            if (r0 != 0) goto L3c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2471109fW.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.linker.LinkerAnchorStreamSwitchContent");
    }
}
