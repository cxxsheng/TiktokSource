package X;

import com.bytedance.android.livesdk.message.model.PrizeNoticeMessage__ProtoDecoder;

/* renamed from: X.09q3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2536409q3 {
    public static InterfaceC21248117ym LIZIZ() {
        return PrizeNoticeMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.PrizeNoticeMessage LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.PrizeNoticeMessage r2 = new com.bytedance.android.livesdk.message.model.PrizeNoticeMessage
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate r0 = r2.getDelegate()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r0.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.09q3 r0 = com.bytedance.android.livesdk.message.model.PrizeNoticeMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.PrizeNoticeMessage__ProtoDecoder.meta_asset_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L30
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.assetId = r0
        L30:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.PrizeNoticeMessage__ProtoDecoder.meta_image_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L40
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdk.message.model.PrizeNoticeMessage$ImageInfo r0 = (com.bytedance.android.livesdk.message.model.PrizeNoticeMessage.ImageInfo) r0
            r2.imageInfo = r0
        L40:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.PrizeNoticeMessage__ProtoDecoder.meta_landscape_bg_img
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L50
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.ImageModel r0 = (com.bytedance.android.live.base.model.ImageModel) r0
            r2.landscapeBgImg = r0
        L50:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.PrizeNoticeMessage__ProtoDecoder.meta_landscape_content
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L60
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.landscapeContent = r0
        L60:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.PrizeNoticeMessage__ProtoDecoder.meta_play_priority
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L74
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            long r0 = r0.longValue()
            r2.playPriority = r0
        L74:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.PrizeNoticeMessage__ProtoDecoder.meta_extra
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La9
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L82:
            r2.extra = r0
        L84:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.PrizeNoticeMessage__ProtoDecoder.meta_scene_context_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L98
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.sceneContextId = r0
        L98:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.PrizeNoticeMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La8
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        La8:
            return r2
        La9:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.extra
            if (r0 != 0) goto L84
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L82
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2536409q3.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.PrizeNoticeMessage");
    }
}
