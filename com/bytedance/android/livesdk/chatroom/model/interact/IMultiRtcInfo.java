package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ISingingChallengeRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkMicRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMultiRtcInfo extends InterfaceC21248217yn<IMultiRtcInfoBridge>, IMultiRtcInfoBridge {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge
    ICrossRoomLinkmicRtcInfo getCrossRoomLinkmicRtcInfo();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge
    GameBarrageRtcInfo getGameBarrageRtcInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge
    /* synthetic */ IMultiAnchorLinkMicRtcInfoBridge getMultiAnchorLinkMicRtcInfo();

    int getScene();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge
    ISingingChallengeRtcInfo getSingingChallengeRtcInfo();

    IVideoDuoBattleRtcInfo getVideoDuoBattleRtcInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge
    IVideoEqualRoomRtcInfo getVideoEqualRoomRtcInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge
    IVideoPositionRtcInfo getVideoPositionRtcInfo();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247917yk LJI;
        public static final C21247917yk LJII;
        public static final C21247817yj LJIIIIZZ;

        static {
            C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 1, C260330A2a.LIZJ, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("video_equal_room_rtc_info", 2, new C21247617yh("webcast.data.VideoEqualRoomRtcInfo"), AFLambdaS301S0000000_5.get$arr$(919));
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("singing_challenge_rtc_info", 4, new C21247617yh("webcast.data.SingingChallengeRtcInfo"), AFLambdaS301S0000000_5.get$arr$(917));
            LIZLLL = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("cross_room_linkmic_rtc_info", 5, new C21247617yh("webcast.data.CrossRoomLinkmicRtcInfo"), AFLambdaS301S0000000_5.get$arr$(915));
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("video_duo_battle_rtc_info", 6, new C21247617yh("webcast.data.VideoDUOBattleRtcInfo"), AFLambdaS301S0000000_5.get$arr$(918));
            LJFF = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("video_position_rtc_info", 7, new C21247617yh("webcast.data.VideoPositionRtcInfo"), AFLambdaS301S0000000_5.get$arr$(920));
            LJI = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("game_barrage_rtc_info", 8, new C21247617yh("webcast.data.GameBarrageRtcInfo"), AFLambdaS301S0000000_5.get$arr$(916));
            LJII = c21247917yk7;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk7, c21247917yk2, c21247917yk6, c21247917yk3, c21247917yk5, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMultiRtcInfoExtensionImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiRtcInfo");
            ArrayList arrayList = new ArrayList();
            Class cls = new Class[]{IMultiRtcInfoBridge.class}[0];
            if (cls instanceof Class) {
                arrayList.add(cls);
            }
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 7);
            LJIIIIZZ = new C21247817yj(IMultiRtcInfoExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
