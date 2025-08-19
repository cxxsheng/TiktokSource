package X;

import com.bytedance.android.livesdk.chatroom.model.interact.MultiAnchorLinkmicRtcInfo__ProtoDecoder;

/* renamed from: X.0AJ0, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AJ0 {
    public static InterfaceC21248117ym LIZIZ() {
        return MultiAnchorLinkmicRtcInfo__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.chatroom.model.interact.MultiAnchorLinkmicRtcInfo LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.chatroom.model.interact.MultiAnchorLinkmicRtcInfo r2 = new com.bytedance.android.livesdk.chatroom.model.interact.MultiAnchorLinkmicRtcInfo
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AJ0 r0 = com.bytedance.android.livesdk.chatroom.model.interact.MultiAnchorLinkmicRtcInfo__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.MultiAnchorLinkmicRtcInfo__ProtoDecoder.meta_push_stream_mode_rtc_map
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L43
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L26:
            r2.pushStreamModeRTCMap = r0
        L28:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.MultiAnchorLinkmicRtcInfo__ProtoDecoder.meta_rtc_info_map
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L39
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L36:
            r2.rtcInfoMap = r0
        L38:
            return r2
        L39:
            java.util.Map<java.lang.Long, java.lang.String> r0 = r2.rtcInfoMap
            if (r0 != 0) goto L38
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L36
        L43:
            java.util.Map<java.lang.Long, java.lang.String> r0 = r2.pushStreamModeRTCMap
            if (r0 != 0) goto L28
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AJ0.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.chatroom.model.interact.MultiAnchorLinkmicRtcInfo");
    }
}
