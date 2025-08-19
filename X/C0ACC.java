package X;

import com.bytedance.android.livesdkapi.depend.message.ShowMultiCameraMessage__ProtoDecoder;

/* renamed from: X.0ACC, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ACC {
    public static InterfaceC21248117ym LIZIZ() {
        return ShowMultiCameraMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.message.ShowMultiCameraMessage LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.message.ShowMultiCameraMessage r2 = new com.bytedance.android.livesdkapi.depend.message.ShowMultiCameraMessage
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate r0 = r2.getDelegate()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r0.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0ACC r0 = com.bytedance.android.livesdkapi.depend.message.ShowMultiCameraMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.ShowMultiCameraMessage__ProtoDecoder.meta_camera_infos
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L51
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L2a:
            r2.cameraInfos = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.ShowMultiCameraMessage__ProtoDecoder.meta_randomly_break_up_time
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L40
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.randomTime = r0
        L40:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.ShowMultiCameraMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L50
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        L50:
            return r2
        L51:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo> r0 = r2.cameraInfos
            if (r0 != 0) goto L2c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ACC.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.message.ShowMultiCameraMessage");
    }
}
