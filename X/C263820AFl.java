package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance__ProtoDecoder;

/* renamed from: X.0AFl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263820AFl {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomAppearance__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance r2 = new com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AFl r0 = com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance__ProtoDecoder.meta_up_right_stats_display_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.mTopRightShowType = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance__ProtoDecoder.meta_blur_placeholder_img
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.ImageModel r0 = (com.bytedance.android.live.base.model.ImageModel) r0
            r2.blurImage = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance__ProtoDecoder.meta_head_bubble
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.HeadBubble r0 = (com.bytedance.android.livesdkapi.depend.model.live.HeadBubble) r0
            r2.bubble = r0
        L4c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance__ProtoDecoder.meta_cover_dynamic_mask
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.ImageModel r0 = (com.bytedance.android.live.base.model.ImageModel) r0
            r2.coverDynamicMask = r0
        L5c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance__ProtoDecoder.meta_preview_style
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L70
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.previewStyle = r0
        L70:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance__ProtoDecoder.meta_toolbar_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lab
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L7e:
            r2.toolbarConfigList = r0
        L80:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance__ProtoDecoder.meta_horizontal_background
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L90
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.ImageModel r0 = (com.bytedance.android.live.base.model.ImageModel) r0
            r2.horizontalBackground = r0
        L90:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance__ProtoDecoder.meta_content_tags
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La1
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L9e:
            r2.contentTags = r0
        La0:
            return r2
        La1:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.ContentTag> r0 = r2.contentTags
            if (r0 != 0) goto La0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L9e
        Lab:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.VSToolbarConfigData> r0 = r2.toolbarConfigList
            if (r0 != 0) goto L80
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L7e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C263820AFl.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance");
    }
}
