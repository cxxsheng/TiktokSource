package com.bytedance.android.livesdk.chatroom.model;

import X.C1IG2;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS53S0000000_52;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class BannerInRoomCollection__ProtoDecoder implements IProtoDecoder<BannerInRoomCollection> {
    public static final C1IG2 Companion;
    public static final InterfaceC21248117ym<BannerInRoomCollection> META;
    public static final InterfaceC21252217zR meta_activity_interactive;
    public static final InterfaceC21252217zR meta_activity_top_right;
    public static final InterfaceC21252217zR meta_activity_vs_bottom_right;
    public static final InterfaceC21252217zR meta_activity_vs_interactive;
    public static final InterfaceC21252217zR meta_bottom_right;
    public static final InterfaceC21252217zR meta_gift_panel;
    public static final InterfaceC21252217zR meta_live_scene;
    public static final InterfaceC21252217zR meta_middle;
    public static final InterfaceC21252217zR meta_retain_consult;
    public static final InterfaceC21252217zR meta_top_left;
    public static final InterfaceC21252217zR meta_top_right;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_activity_interactive$_anonymous_$2() {
        BannerInRoomCollection_BannerInfo__ProtoDecoder.Companion.getClass();
        return BannerInRoomCollection_BannerInfo__ProtoDecoder.META;
    }

    public static final Type meta_activity_top_right$_anonymous_$0() {
        BannerInRoomCollection_BannerInfo__ProtoDecoder.Companion.getClass();
        return BannerInRoomCollection_BannerInfo__ProtoDecoder.META;
    }

    public static final Type meta_activity_vs_bottom_right$_anonymous_$3() {
        BannerInRoomCollection_BannerInfo__ProtoDecoder.Companion.getClass();
        return BannerInRoomCollection_BannerInfo__ProtoDecoder.META;
    }

    public static final Type meta_activity_vs_interactive$_anonymous_$8() {
        BannerInRoomCollection_BannerInfo__ProtoDecoder.Companion.getClass();
        return BannerInRoomCollection_BannerInfo__ProtoDecoder.META;
    }

    public static final Type meta_bottom_right$_anonymous_$1() {
        BannerInRoomCollection_BannerInfo__ProtoDecoder.Companion.getClass();
        return BannerInRoomCollection_BannerInfo__ProtoDecoder.META;
    }

    public static final Type meta_gift_panel$_anonymous_() {
        BannerInRoomCollection_BannerInfo__ProtoDecoder.Companion.getClass();
        return BannerInRoomCollection_BannerInfo__ProtoDecoder.META;
    }

    public static final Type meta_live_scene$_anonymous_$7() {
        BannerInRoomCollection_BannerInfo__ProtoDecoder.Companion.getClass();
        return BannerInRoomCollection_BannerInfo__ProtoDecoder.META;
    }

    public static final Type meta_middle$_anonymous_$9() {
        BannerInRoomCollection_BannerInfo__ProtoDecoder.Companion.getClass();
        return BannerInRoomCollection_BannerInfo__ProtoDecoder.META;
    }

    public static final Type meta_retain_consult$_anonymous_$5() {
        BannerInRoomCollection_BannerInfo__ProtoDecoder.Companion.getClass();
        return BannerInRoomCollection_BannerInfo__ProtoDecoder.META;
    }

    public static final Type meta_top_left$_anonymous_$4() {
        BannerInRoomCollection_BannerInfo__ProtoDecoder.Companion.getClass();
        return BannerInRoomCollection_BannerInfo__ProtoDecoder.META;
    }

    public static final Type meta_top_right$_anonymous_$6() {
        BannerInRoomCollection_BannerInfo__ProtoDecoder.Companion.getClass();
        return BannerInRoomCollection_BannerInfo__ProtoDecoder.META;
    }

    static {
        C1IG2 c1ig2 = new C1IG2();
        Companion = c1ig2;
        C21247917yk c21247917yk = new C21247917yk("gift_panel", 3, new C21247617yh("webcast.data.BannerContainer"), new AObjectS53S0000000_52(3));
        meta_gift_panel = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("activity_top_right", 5, new C21247617yh("webcast.data.BannerContainer"), new AObjectS53S0000000_52(6));
        meta_activity_top_right = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("bottom_right", 2, new C21247617yh("webcast.data.BannerContainer"), new AObjectS53S0000000_52(7));
        meta_bottom_right = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("activity_interactive", 9, new C21247617yh("webcast.data.BannerContainer"), new AObjectS53S0000000_52(8));
        meta_activity_interactive = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("activity_vs_bottom_right", 10, new C21247617yh("webcast.data.BannerContainer"), new AObjectS53S0000000_52(9));
        meta_activity_vs_bottom_right = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("top_left", 6, new C21247617yh("webcast.data.BannerContainer"), new AObjectS53S0000000_52(10));
        meta_top_left = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("retain_consult", 11, new C21247617yh("webcast.data.BannerContainer"), new AObjectS53S0000000_52(11));
        meta_retain_consult = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("top_right", 1, new C21247617yh("webcast.data.BannerContainer"), new AObjectS53S0000000_52(12));
        meta_top_right = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("live_scene", 7, new C21247617yh("webcast.data.BannerContainer"), new AObjectS53S0000000_52(13));
        meta_live_scene = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("activity_vs_interactive", 8, new C21247617yh("webcast.data.BannerContainer"), new AObjectS53S0000000_52(4));
        meta_activity_vs_interactive = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("middle", 4, new C21247617yh("webcast.data.BannerContainer"), new AObjectS53S0000000_52(5));
        meta_middle = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk8, c21247917yk11, c21247917yk9, c21247917yk10, c21247917yk, c21247917yk6, c21247917yk3, c21247917yk5, c21247917yk7, c21247917yk4};
        BannerInRoomCollection__ProtoDecoder$Companion$META$1 bannerInRoomCollection__ProtoDecoder$Companion$META$1 = new BannerInRoomCollection__ProtoDecoder$Companion$META$1(c1ig2);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BannerData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247817yj(BannerInRoomCollection.class, c21247617yh, arrayList, arrayList2, bannerInRoomCollection__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public BannerInRoomCollection decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1IG2.LIZ(flexDataNode);
    }
}
