package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C264600AIl;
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
public final class MultiRtcInfo__ProtoDecoder implements IProtoDecoder<MultiRtcInfo> {
    public static final C264600AIl Companion;
    public static final InterfaceC21248117ym<MultiRtcInfo> META;
    public static final InterfaceC21252217zR meta_cross_room_linkmic_rtc_info;
    public static final InterfaceC21252217zR meta_game_barrage_rtc_info;
    public static final InterfaceC21252217zR meta_multi_anchor_linkmic_rtc_info;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_singing_challenge_rtc_info;
    public static final InterfaceC21252217zR meta_video_duo_battle_rtc_info;
    public static final InterfaceC21252217zR meta_video_equal_room_rtc_info;
    public static final InterfaceC21252217zR meta_video_position_rtc_info;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_cross_room_linkmic_rtc_info$_anonymous_$0() {
        CrossRoomLinkmicRtcInfo.Companion.getClass();
        return CrossRoomLinkmicRtcInfo.META;
    }

    public static final Type meta_game_barrage_rtc_info$_anonymous_$2() {
        GameBarrageRtcInfo.Companion.getClass();
        return GameBarrageRtcInfo.META;
    }

    public static final Type meta_multi_anchor_linkmic_rtc_info$_anonymous_$4() {
        MultiAnchorLinkmicRtcInfo__ProtoDecoder.Companion.getClass();
        return MultiAnchorLinkmicRtcInfo__ProtoDecoder.META;
    }

    public static final Type meta_singing_challenge_rtc_info$_anonymous_$1() {
        SingingChallengeRtcInfo__ProtoDecoder.Companion.getClass();
        return SingingChallengeRtcInfo__ProtoDecoder.META;
    }

    public static final Type meta_video_duo_battle_rtc_info$_anonymous_() {
        VideoDuoBattleRtcInfo.Companion.getClass();
        return VideoDuoBattleRtcInfo.META;
    }

    public static final Type meta_video_equal_room_rtc_info$_anonymous_$5() {
        VideoEqualRoomRtcInfo__ProtoDecoder.Companion.getClass();
        return VideoEqualRoomRtcInfo__ProtoDecoder.META;
    }

    public static final Type meta_video_position_rtc_info$_anonymous_$3() {
        VideoPositionRtcInfo.Companion.getClass();
        return VideoPositionRtcInfo.META;
    }

    static {
        C264600AIl c264600AIl = new C264600AIl();
        Companion = c264600AIl;
        C21247917yk c21247917yk = new C21247917yk("video_duo_battle_rtc_info", 6, new C21247617yh("webcast.data.VideoDUOBattleRtcInfo"), new AObjectS15S0000000_5(136));
        meta_video_duo_battle_rtc_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("cross_room_linkmic_rtc_info", 5, new C21247617yh("webcast.data.CrossRoomLinkmicRtcInfo"), new AObjectS15S0000000_5(137));
        meta_cross_room_linkmic_rtc_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("singing_challenge_rtc_info", 4, new C21247617yh("webcast.data.SingingChallengeRtcInfo"), new AObjectS15S0000000_5(138));
        meta_singing_challenge_rtc_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(Scene.SCENE_SERVICE, 1, C260330A2a.LIZJ, null);
        meta_scene = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("game_barrage_rtc_info", 8, new C21247617yh("webcast.data.GameBarrageRtcInfo"), new AObjectS15S0000000_5(139));
        meta_game_barrage_rtc_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("video_position_rtc_info", 7, new C21247617yh("webcast.data.VideoPositionRtcInfo"), new AObjectS15S0000000_5(106));
        meta_video_position_rtc_info = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("multi_anchor_linkmic_rtc_info", 3, new C21247617yh("webcast.data.MultiAnchorLinkmicRtcInfo"), new AObjectS15S0000000_5(107));
        meta_multi_anchor_linkmic_rtc_info = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("video_equal_room_rtc_info", 2, new C21247617yh("webcast.data.VideoEqualRoomRtcInfo"), new AObjectS15S0000000_5(109));
        meta_video_equal_room_rtc_info = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk5, c21247917yk6, c21247917yk8, c21247917yk3, c21247917yk, c21247917yk7, c21247917yk4};
        MultiRtcInfo__ProtoDecoder$Companion$META$1 multiRtcInfo__ProtoDecoder$Companion$META$1 = new MultiRtcInfo__ProtoDecoder$Companion$META$1(c264600AIl);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiRtcInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(MultiRtcInfo.class, c21247617yh, arrayList, arrayList2, multiRtcInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MultiRtcInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264600AIl.LIZ(flexDataNode);
    }
}
