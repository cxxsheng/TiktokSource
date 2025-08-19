package X;

import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection;
import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IG2, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IG2 {
    public static InterfaceC21248117ym LIZIZ() {
        return BannerInRoomCollection__ProtoDecoder.META;
    }

    public static BannerInRoomCollection LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BannerInRoomCollection bannerInRoomCollection = new BannerInRoomCollection();
        ((ReflectiveFlexDataNode) bannerInRoomCollection.getDataNode()).setupFieldValueMapFrom(dataNode);
        BannerInRoomCollection__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BannerInRoomCollection__ProtoDecoder.meta_gift_panel;
        if (dataNode.contains(interfaceC21252217zR)) {
            bannerInRoomCollection.giftPanelBanner = (BannerInRoomCollection.BannerInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BannerInRoomCollection__ProtoDecoder.meta_activity_top_right;
        if (dataNode.contains(interfaceC21252217zR2)) {
            bannerInRoomCollection.activityTopRightBanner = (BannerInRoomCollection.BannerInfo) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BannerInRoomCollection__ProtoDecoder.meta_bottom_right;
        if (dataNode.contains(interfaceC21252217zR3)) {
            bannerInRoomCollection.bottomRightBanner = (BannerInRoomCollection.BannerInfo) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BannerInRoomCollection__ProtoDecoder.meta_activity_interactive;
        if (dataNode.contains(interfaceC21252217zR4)) {
            bannerInRoomCollection.activityInteractive = (BannerInRoomCollection.BannerInfo) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = BannerInRoomCollection__ProtoDecoder.meta_activity_vs_bottom_right;
        if (dataNode.contains(interfaceC21252217zR5)) {
            bannerInRoomCollection.activityVSBottomRight = (BannerInRoomCollection.BannerInfo) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = BannerInRoomCollection__ProtoDecoder.meta_top_left;
        if (dataNode.contains(interfaceC21252217zR6)) {
            bannerInRoomCollection.topLeftActivityBanner = (BannerInRoomCollection.BannerInfo) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = BannerInRoomCollection__ProtoDecoder.meta_retain_consult;
        if (dataNode.contains(interfaceC21252217zR7)) {
            bannerInRoomCollection.retainConsult = (BannerInRoomCollection.BannerInfo) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = BannerInRoomCollection__ProtoDecoder.meta_top_right;
        if (dataNode.contains(interfaceC21252217zR8)) {
            bannerInRoomCollection.topRightBanner = (BannerInRoomCollection.BannerInfo) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = BannerInRoomCollection__ProtoDecoder.meta_live_scene;
        if (dataNode.contains(interfaceC21252217zR9)) {
            bannerInRoomCollection.sceneBanner = (BannerInRoomCollection.BannerInfo) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = BannerInRoomCollection__ProtoDecoder.meta_activity_vs_interactive;
        if (dataNode.contains(interfaceC21252217zR10)) {
            bannerInRoomCollection.activityVSInteractive = (BannerInRoomCollection.BannerInfo) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = BannerInRoomCollection__ProtoDecoder.meta_middle;
        if (dataNode.contains(interfaceC21252217zR11)) {
            bannerInRoomCollection.middleBanner = (BannerInRoomCollection.BannerInfo) dataNode.get(interfaceC21252217zR11);
        }
        return bannerInRoomCollection;
    }
}
