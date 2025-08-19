package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A6P;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MultiLiveCoreInfo__ProtoDecoder implements IProtoDecoder<MultiLiveCoreInfo> {
    public static final C0A6P Companion;
    public static final InterfaceC21248117ym<MultiLiveCoreInfo> META;
    public static final InterfaceC21252217zR meta_ktv_live_core_info;
    public static final InterfaceC21252217zR meta_multi_anchor_linkmic_live_core_info;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_singing_challenge_live_core_info;
    public static final InterfaceC21252217zR meta_video_duo_battle_live_core_info;
    public static final InterfaceC21252217zR meta_video_equal_room_live_core_info;
    public static final InterfaceC21252217zR meta_video_position_live_core_info;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_ktv_live_core_info$_anonymous_$2() {
        KTVLiveCoreInfo__ProtoDecoder.Companion.getClass();
        return KTVLiveCoreInfo__ProtoDecoder.META;
    }

    public static final Type meta_multi_anchor_linkmic_live_core_info$_anonymous_$4() {
        MultiAnchorLinkmicLiveCoreInfo__ProtoDecoder.Companion.getClass();
        return MultiAnchorLinkmicLiveCoreInfo__ProtoDecoder.META;
    }

    public static final Type meta_singing_challenge_live_core_info$_anonymous_$0() {
        SingingChallengeLiveCoreInfo__ProtoDecoder.Companion.getClass();
        return SingingChallengeLiveCoreInfo__ProtoDecoder.META;
    }

    public static final Type meta_video_duo_battle_live_core_info$_anonymous_$3() {
        VideoDuoBattleLiveCoreInfo__ProtoDecoder.Companion.getClass();
        return VideoDuoBattleLiveCoreInfo__ProtoDecoder.META;
    }

    public static final Type meta_video_equal_room_live_core_info$_anonymous_$1() {
        VideoEqualRoomLiveCoreInfo__ProtoDecoder.Companion.getClass();
        return VideoEqualRoomLiveCoreInfo__ProtoDecoder.META;
    }

    public static final Type meta_video_position_live_core_info$_anonymous_() {
        VideoPositionLiveCoreInfo.Companion.getClass();
        return VideoPositionLiveCoreInfo.META;
    }

    static {
        C0A6P c0a6p = new C0A6P();
        Companion = c0a6p;
        C21247917yk c21247917yk = new C21247917yk("video_position_live_core_info", 7, new C21247617yh("webcast.data.VideoPositionLiveCoreInfo"), new AObjectS15S0000000_5(130));
        meta_video_position_live_core_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(Scene.SCENE_SERVICE, 1, C260330A2a.LIZJ, null);
        meta_scene = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("singing_challenge_live_core_info", 5, new C21247617yh("webcast.data.SingingChallengeLiveCoreInfo"), new AObjectS15S0000000_5(131));
        meta_singing_challenge_live_core_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("video_equal_room_live_core_info", 2, new C21247617yh("webcast.data.VideoEqualRoomLiveCoreInfo"), new AObjectS15S0000000_5(132));
        meta_video_equal_room_live_core_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("ktv_live_core_info", 3, new C21247617yh("webcast.data.KTVLiveCoreInfo"), new AObjectS15S0000000_5(133));
        meta_ktv_live_core_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("video_duo_battle_live_core_info", 6, new C21247617yh("webcast.data.VideoDUOBattleLiveCoreInfo"), new AObjectS15S0000000_5(134));
        meta_video_duo_battle_live_core_info = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("multi_anchor_linkmic_live_core_info", 4, new C21247617yh("webcast.data.MultiAnchorLinkmicLiveCoreInfo"), new AObjectS15S0000000_5(135));
        meta_multi_anchor_linkmic_live_core_info = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk3, c21247917yk4, c21247917yk7, c21247917yk6, c21247917yk, c21247917yk2};
        MultiLiveCoreInfo__ProtoDecoder$Companion$META$1 multiLiveCoreInfo__ProtoDecoder$Companion$META$1 = new MultiLiveCoreInfo__ProtoDecoder$Companion$META$1(c0a6p);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiLiveCoreInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(MultiLiveCoreInfo.class, c21247617yh, arrayList, arrayList2, multiLiveCoreInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MultiLiveCoreInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A6P.LIZ(flexDataNode);
    }
}
