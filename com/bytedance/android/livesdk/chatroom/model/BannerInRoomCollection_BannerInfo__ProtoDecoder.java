package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C1615430s1y;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS39S0000000_32;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection;
import com.bytedance.android.livesdk.gift.model.IBannerInRoom;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class BannerInRoomCollection_BannerInfo__ProtoDecoder implements IProtoDecoder<BannerInRoomCollection.BannerInfo> {
    public static final C1615430s1y Companion;
    public static final InterfaceC21248117ym<BannerInRoomCollection.BannerInfo> META;
    public static final InterfaceC21252217zR meta_animation_image;
    public static final InterfaceC21252217zR meta_banner_list;
    public static final InterfaceC21252217zR meta_collapse;
    public static final InterfaceC21252217zR meta_container_height;
    public static final InterfaceC21252217zR meta_container_type;
    public static final InterfaceC21252217zR meta_container_url;
    public static final InterfaceC21252217zR meta_container_width;
    public static final InterfaceC21252217zR meta_lynx_container_url;
    public static final InterfaceC21252217zR meta_token_list;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_animation_image$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_banner_list$_anonymous_$0() {
        return C21247217yd.LIZJ(IBannerInRoom.class);
    }

    public static final Type meta_collapse$_anonymous_$1() {
        BannerCollapseInfo__ProtoDecoder.Companion.getClass();
        return BannerCollapseInfo__ProtoDecoder.META;
    }

    static {
        C1615430s1y c1615430s1y = new C1615430s1y();
        Companion = c1615430s1y;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("container_height", 5, c0a2z, null);
        meta_container_height = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("lynx_container_url", 7, c260390A2g, null);
        meta_lynx_container_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("container_type", 8, c0a2z, null);
        meta_container_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("animation_image", 3, new C21247617yh("webcast.data.Image"), new AObjectS39S0000000_32(5));
        meta_animation_image = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("banner_list", 2, new C1607280rop(new C21247617yh("webcast.data.Banner")), new AObjectS39S0000000_32(6));
        meta_banner_list = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("container_url", 1, c260390A2g, null);
        meta_container_url = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("token_list", 9, new C1607280rop(c260390A2g), null);
        meta_token_list = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("collapse", 4, new C21247617yh("webcast.data.BannerCollapse"), new AObjectS39S0000000_32(7));
        meta_collapse = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("container_width", 6, c0a2z, null);
        meta_container_width = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk, c21247917yk2, c21247917yk5, c21247917yk3, c21247917yk4, c21247917yk7, c21247917yk8, c21247917yk9};
        BannerInRoomCollection_BannerInfo__ProtoDecoder$Companion$META$1 bannerInRoomCollection_BannerInfo__ProtoDecoder$Companion$META$1 = new BannerInRoomCollection_BannerInfo__ProtoDecoder$Companion$META$1(c1615430s1y);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BannerContainer");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247817yj(BannerInRoomCollection.BannerInfo.class, c21247617yh, arrayList, arrayList2, bannerInRoomCollection_BannerInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public BannerInRoomCollection.BannerInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1615430s1y.LIZ(flexDataNode);
    }
}
