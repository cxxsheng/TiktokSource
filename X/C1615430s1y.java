package X;

import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection_BannerInfo__ProtoDecoder;

/* renamed from: X.0s1y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615430s1y {
    public static InterfaceC21248117ym LIZIZ() {
        return BannerInRoomCollection_BannerInfo__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection.BannerInfo LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection$BannerInfo r2 = new com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection$BannerInfo
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0s1y r0 = com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection_BannerInfo__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection_BannerInfo__ProtoDecoder.meta_container_height
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.height = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection_BannerInfo__ProtoDecoder.meta_lynx_container_url
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.lynxUrl = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection_BannerInfo__ProtoDecoder.meta_container_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L50
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.containerType = r0
        L50:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection_BannerInfo__ProtoDecoder.meta_animation_image
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L60
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.api.IImageModel r0 = (com.bytedance.android.live.api.IImageModel) r0
            r2.animationImage = r0
        L60:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection_BannerInfo__ProtoDecoder.meta_banner_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lbf
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L6e:
            r2.bannerList = r0
        L70:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection_BannerInfo__ProtoDecoder.meta_container_url
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L80
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.h5Url = r0
        L80:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection_BannerInfo__ProtoDecoder.meta_token_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb5
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L8e:
            r2.tokenList = r0
        L90:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection_BannerInfo__ProtoDecoder.meta_collapse
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La0
            java.lang.Object r0 = r3.get(r1)
            X.0AXb r0 = (X.C268400AXb) r0
            r2.collapseInfo = r0
        La0:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection_BannerInfo__ProtoDecoder.meta_container_width
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb4
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.width = r0
        Lb4:
            return r2
        Lb5:
            java.util.List<java.lang.String> r0 = r2.tokenList
            if (r0 != 0) goto L90
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L8e
        Lbf:
            java.util.List<com.bytedance.android.livesdk.gift.model.IBannerInRoom> r0 = r2.bannerList
            if (r0 != 0) goto L70
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1615430s1y.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection$BannerInfo");
    }
}
