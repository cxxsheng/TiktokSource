package X;

import com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom__ProtoDecoder;

/* renamed from: X.0AOx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266280AOx {
    public static InterfaceC21248117ym LIZIZ() {
        return BannerInRoom__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom r2 = new com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AOx r0 = com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom__ProtoDecoder.meta_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.id = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom__ProtoDecoder.meta_uid
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L40
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.uid = r0
        L40:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom__ProtoDecoder.meta_tracking_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L105
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L4e:
            r2.trackingTypes = r0
        L50:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom__ProtoDecoder.meta_title
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L60
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.title = r0
        L60:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom__ProtoDecoder.meta_priority
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L74
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.priority = r0
        L74:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom__ProtoDecoder.meta_extra
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L84
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.extra = r0
        L84:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom__ProtoDecoder.meta_frame_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L98
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.frameType = r0
        L98:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom__ProtoDecoder.meta_image
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La8
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.api.IImageModel r0 = (com.bytedance.android.live.api.IImageModel) r0
            r2.image = r0
        La8:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom__ProtoDecoder.meta_height
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lbc
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.height = r0
        Lbc:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom__ProtoDecoder.meta_text
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcc
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.text = r0
        Lcc:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom__ProtoDecoder.meta_schema_url
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ldc
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.schemaUrl = r0
        Ldc:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom__ProtoDecoder.meta_width
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lf0
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.width = r0
        Lf0:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom__ProtoDecoder.meta_action_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L104
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.actionType = r0
        L104:
            return r2
        L105:
            java.util.List<java.lang.String> r0 = r2.trackingTypes
            if (r0 != 0) goto L50
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C266280AOx.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom");
    }
}
