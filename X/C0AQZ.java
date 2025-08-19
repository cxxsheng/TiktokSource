package X;

import com.bytedance.android.live.base.model.ImageModel__ProtoDecoder;

/* renamed from: X.0AQZ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQZ {
    public static InterfaceC21248117ym LIZIZ() {
        return ImageModel__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.base.model.ImageModel LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.base.model.ImageModel r2 = new com.bytedance.android.live.base.model.ImageModel
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AQZ r0 = com.bytedance.android.live.base.model.ImageModel__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.base.model.ImageModel__ProtoDecoder.meta_image_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.imageType = r0
        L2c:
            X.17zR r1 = com.bytedance.android.live.base.model.ImageModel__ProtoDecoder.meta_content
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.ImageModel$Content r0 = (com.bytedance.android.live.base.model.ImageModel.Content) r0
            r2.content = r0
        L3c:
            X.17zR r1 = com.bytedance.android.live.base.model.ImageModel__ProtoDecoder.meta_uri
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.mUri = r0
        L4c:
            X.17zR r1 = com.bytedance.android.live.base.model.ImageModel__ProtoDecoder.meta_avg_color
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.avgColor = r0
        L5c:
            X.17zR r1 = com.bytedance.android.live.base.model.ImageModel__ProtoDecoder.meta_open_web_url
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.schema = r0
        L6c:
            X.17zR r1 = com.bytedance.android.live.base.model.ImageModel__ProtoDecoder.meta_url_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb9
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L7a:
            r2.mUrls = r0
        L7c:
            X.17zR r1 = com.bytedance.android.live.base.model.ImageModel__ProtoDecoder.meta_is_animated
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L90
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.isAnimated = r0
        L90:
            X.17zR r1 = com.bytedance.android.live.base.model.ImageModel__ProtoDecoder.meta_height
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La4
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.height = r0
        La4:
            X.17zR r1 = com.bytedance.android.live.base.model.ImageModel__ProtoDecoder.meta_width
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb8
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.width = r0
        Lb8:
            return r2
        Lb9:
            java.util.List<java.lang.String> r0 = r2.mUrls
            if (r0 != 0) goto L7c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L7a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AQZ.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.base.model.ImageModel");
    }
}
