package X;

import com.bytedance.android.livesdk.message.linker.ChangePlayModeData__ProtoDecoder;

/* renamed from: X.0A6C, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A6C {
    public static InterfaceC21248117ym LIZIZ() {
        return ChangePlayModeData__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.linker.ChangePlayModeData LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.linker.ChangePlayModeData r2 = new com.bytedance.android.livesdk.message.linker.ChangePlayModeData
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0A6C r0 = com.bytedance.android.livesdk.message.linker.ChangePlayModeData__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.linker.ChangePlayModeData__ProtoDecoder.meta_linked_users
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc2
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L26:
            r2.mLinkedUsers = r0
        L28:
            X.17zR r1 = com.bytedance.android.livesdk.message.linker.ChangePlayModeData__ProtoDecoder.meta_play_modes
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb7
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L36:
            r2.playModes = r0
        L38:
            X.17zR r1 = com.bytedance.android.livesdk.message.linker.ChangePlayModeData__ProtoDecoder.meta_version
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.version = r0
        L4c:
            X.17zR r1 = com.bytedance.android.livesdk.message.linker.ChangePlayModeData__ProtoDecoder.meta_rtc_ext_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.rtcExtInfo = r0
        L5c:
            X.17zR r1 = com.bytedance.android.livesdk.message.linker.ChangePlayModeData__ProtoDecoder.meta_live_core_ext_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.liveCoreExtInfo = r0
        L6c:
            X.17zR r1 = com.bytedance.android.livesdk.message.linker.ChangePlayModeData__ProtoDecoder.meta_multi_live_core_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo r0 = (com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo) r0
            r2.multiLiveCoreInfo = r0
        L7c:
            X.17zR r1 = com.bytedance.android.livesdk.message.linker.ChangePlayModeData__ProtoDecoder.meta_multi_rtc_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L8c
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo r0 = (com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo) r0
            r2.multiRtcInfo = r0
        L8c:
            X.17zR r1 = com.bytedance.android.livesdk.message.linker.ChangePlayModeData__ProtoDecoder.meta_linker_content_map
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lad
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L9a:
            r2.linkerContentMap = r0
        L9c:
            X.17zR r1 = com.bytedance.android.livesdk.message.linker.ChangePlayModeData__ProtoDecoder.meta_client_ui_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lac
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r0 = (com.bytedance.android.livesdkapi.depend.message.ClientUIInfo) r0
            r2.clientUiInfo = r0
        Lac:
            return r2
        Lad:
            java.util.Map<java.lang.Long, com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge> r0 = r2.linkerContentMap
            if (r0 != 0) goto L9c
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L9a
        Lb7:
            java.util.List<java.lang.Integer> r0 = r2.playModes
            if (r0 != 0) goto L38
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L36
        Lc2:
            java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser> r0 = r2.mLinkedUsers
            if (r0 != 0) goto L28
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0A6C.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.linker.ChangePlayModeData");
    }
}
