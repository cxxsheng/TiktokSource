package X;

/* renamed from: X.0AB5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AB5 {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayStreamUrl LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayStreamUrl r2 = new com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayStreamUrl
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AB5 r0 = com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayStreamUrl__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayStreamUrl__ProtoDecoder.meta_stream_addr_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4d
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L26:
            r2.streamAddrList = r0
        L28:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayStreamUrl__ProtoDecoder.meta_play_align_offset
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.playAlignOffset = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayStreamUrl__ProtoDecoder.meta_default_resolution_key
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.defaultResolutionKey = r0
        L4c:
            return r2
        L4d:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayStreamUrl$StreamAddr> r0 = r2.streamAddrList
            if (r0 != 0) goto L28
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AB5.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayStreamUrl");
    }
}
