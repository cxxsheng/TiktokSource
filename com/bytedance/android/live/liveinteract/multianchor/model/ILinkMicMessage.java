package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2566809ux;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.plantform.model.IMCUContent;
import com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData;
import com.bytedance.android.livesdk.chatroom.model.interact.IMultiRtcInfo;
import com.bytedance.android.livesdk.link.model.ILinkerGame;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface ILinkMicMessage extends InterfaceC21248217yn<ILinkMicMessageBridge>, ILinkMicMessageBridge {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getAnchorLinkMicId();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    String getAnchorLinkMicIdStr();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    /* synthetic */ long getChannelId();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    C2566809ux getChorusCDNInfo();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    String getFunctionType2();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    ILinkmicMediaInfoBridge getGuestLinkMicInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    IImageModel getInviteImage();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    String getInvitePrompt();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    String getInviteSubtitle();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    JoinChannelData getJoinChannelData();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    ILinkerGame getLinkGameInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    List<IAnchorLinkUserBridge> getLinkedListUsers();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    Map<Long, IRoomLinkerContentBridge> getLinkerContentMap();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    String getLinkerSessionId();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    String getLiveCoreExtInfo();

    long getMatchType();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    IMCUContent getMcuContent();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    IMultiLiveCoreInfoBridge getMultiLiveCoreInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    IMultiRtcInfo getMultiRtcInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    List<Integer> getPlayModes();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    int getPushRtcType();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    String getRemoteLinkerSessionId();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    String getReplyPrompts();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    int getReplyType();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    String getRivalLinkmicIdStr();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    String getRtcExtInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    long getScene();

    String getScoreUpdateLogId();

    int getSwitchPlayMode();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge, X.C0C9G
    /* synthetic */ long getType();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    int getUiLayout();

    int getUpdateMessageFrom();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    long getVersion();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    void setChorusCDNInfo(C2566809ux c2566809ux);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    void setInviteImage(IImageModel iImageModel);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    void setInvitePrompt(String str);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    void setInviteSubtitle(String str);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    void setJoinChannelData(JoinChannelData joinChannelData);

    void setLinkedListUsers(List<IAnchorLinkUserBridge> list);

    void setLinkerContentMap(Map<Long, ? extends IRoomLinkerContentBridge> map);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    void setLinkerSessionId(String str);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    void setPushRtcType(int i);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    void setRemoteLinkerSessionId(String str);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    void setRivalLinkmicIdStr(String str);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    void setScene(long j);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    void setUiLayout(int i);

    /* loaded from: classes51.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247917yk LJI;
        public static final C21247917yk LJII;
        public static final C21247917yk LJIIIIZZ;
        public static final C21247917yk LJIIIZ;
        public static final C21247917yk LJIIJ;
        public static final C21247917yk LJIIJJI;
        public static final C21247917yk LJIIL;
        public static final C21247917yk LJIILIIL;
        public static final C21247917yk LJIILJJIL;
        public static final C21247917yk LJIILL;
        public static final C21247917yk LJIILLIIL;
        public static final C21247917yk LJIIZILJ;
        public static final C21247917yk LJIJ;
        public static final C21247917yk LJIJI;
        public static final C21247917yk LJIJJ;
        public static final C21247917yk LJIJJLI;
        public static final C21247917yk LJIL;
        public static final C21247917yk LJJ;
        public static final C21247917yk LJJI;
        public static final C21247917yk LJJIFFI;
        public static final C21247917yk LJJII;
        public static final C21247917yk LJJIII;
        public static final C21247917yk LJJIIJ;
        public static final C21247917yk LJJIIJZLJL;
        public static final C21247917yk LJJIIZ;
        public static final C21247917yk LJJIIZI;
        public static final C21247817yj LJJIJ;

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("score_update_log_id", 82, c260390A2g, null);
            LIZIZ = c21247917yk;
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("update_message_from", 84, c260330A2a, null);
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("switch_play_mode", 83, c260330A2a, null);
            LIZLLL = c21247917yk3;
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk4 = new C21247917yk("match_type", 18, c0a2z, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("anchor_linkmic_id_str", 37, c260390A2g, null);
            LJFF = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("anchor_linkmic_id", 4, c0a2z, null);
            LJI = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("live_core_ext_info", 70, c260390A2g, null);
            LJII = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("ui_layout", 72, c260330A2a, null);
            LJIIIIZZ = c21247917yk8;
            C21247917yk c21247917yk9 = new C21247917yk("reply_prompts", 48, c260390A2g, null);
            LJIIIZ = c21247917yk9;
            C21247917yk c21247917yk10 = new C21247917yk(Scene.SCENE_SERVICE, 43, c0a2z, null);
            LJIIJ = c21247917yk10;
            C21247917yk c21247917yk11 = new C21247917yk("reply_type", 47, c260330A2a, null);
            LJIIJJI = c21247917yk11;
            C21247917yk c21247917yk12 = new C21247917yk("mcu_content", 86, new C21247617yh("webcast.data.MCUContent"), AFLambdaS301S0000000_5.get$arr$(598));
            LJIIL = c21247917yk12;
            C21247917yk c21247917yk13 = new C21247917yk("multi_rtc_info", 61, new C21247617yh("webcast.data.MultiRtcInfo"), AFLambdaS301S0000000_5.get$arr$(600));
            LJIILIIL = c21247917yk13;
            C21247917yk c21247917yk14 = new C21247917yk("rtc_ext_info", 32, c260390A2g, null);
            LJIILJJIL = c21247917yk14;
            C21247917yk c21247917yk15 = new C21247917yk("guest_linkmic_info", 85, new C21247617yh("webcast.data.LinkmicMediaInfo"), AFLambdaS301S0000000_5.get$arr$(592));
            LJIILL = c21247917yk15;
            C21247917yk c21247917yk16 = new C21247917yk("multi_live_core_info", 62, new C21247617yh("webcast.data.MultiLiveCoreInfo"), AFLambdaS301S0000000_5.get$arr$(599));
            LJIILLIIL = c21247917yk16;
            C21247917yk c21247917yk17 = new C21247917yk("play_modes", 57, new C1607280rop(c260330A2a), null);
            LJIIZILJ = c21247917yk17;
            C21247917yk c21247917yk18 = new C21247917yk("linked_list_users", 58, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(596));
            LJIJ = c21247917yk18;
            C21247917yk c21247917yk19 = new C21247917yk("version", 66, c0a2z, null);
            LJIJI = c21247917yk19;
            C21247917yk c21247917yk20 = new C21247917yk("linker_content_map", 76, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), AFLambdaS301S0000000_5.get$arr$(597));
            LJIJJ = c21247917yk20;
            C21247917yk c21247917yk21 = new C21247917yk("function_type", 77, c260390A2g, null);
            LJIJJLI = c21247917yk21;
            C21247917yk c21247917yk22 = new C21247917yk("rival_linkmic_id_str", 40, c260390A2g, null);
            LJIL = c21247917yk22;
            C21247917yk c21247917yk23 = new C21247917yk("linker_session_id", 93, c260390A2g, null);
            LJJ = c21247917yk23;
            C21247917yk c21247917yk24 = new C21247917yk("remote_linker_session_id", 94, c260390A2g, null);
            LJJI = c21247917yk24;
            C21247917yk c21247917yk25 = new C21247917yk("link_game_info", 95, new C21247617yh("webcast.data.LinkGameInfo"), AFLambdaS301S0000000_5.get$arr$(595));
            LJJIFFI = c21247917yk25;
            C21247917yk c21247917yk26 = new C21247917yk("invite_image", 96, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(593));
            LJJII = c21247917yk26;
            C21247917yk c21247917yk27 = new C21247917yk("invite_prompt", 97, c260390A2g, null);
            LJJIII = c21247917yk27;
            C21247917yk c21247917yk28 = new C21247917yk("invite_subtitle", 105, c260390A2g, null);
            LJJIIJ = c21247917yk28;
            C21247917yk c21247917yk29 = new C21247917yk("join_channel_data", 98, new C21247617yh("webcast.data.LinkmicJoinChannelData"), AFLambdaS301S0000000_5.get$arr$(594));
            LJJIIJZLJL = c21247917yk29;
            C21247917yk c21247917yk30 = new C21247917yk("chorus_cdn_info", 103, new C21247617yh("webcast.data.ChorusCDNInfo"), AFLambdaS301S0000000_5.get$arr$(591));
            LJJIIZ = c21247917yk30;
            C21247917yk c21247917yk31 = new C21247917yk("push_rtc_type", 106, c260330A2a, null);
            LJJIIZI = c21247917yk31;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk14, c21247917yk15, c21247917yk9, c21247917yk12, c21247917yk20, c21247917yk13, c21247917yk23, c21247917yk3, c21247917yk10, c21247917yk6, c21247917yk17, c21247917yk30, c21247917yk5, c21247917yk8, c21247917yk4, c21247917yk16, c21247917yk22, c21247917yk27, c21247917yk26, c21247917yk21, c21247917yk31, c21247917yk, c21247917yk11, c21247917yk24, c21247917yk19, c21247917yk28, c21247917yk25, c21247917yk2, c21247917yk29, c21247917yk18};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkMicMessageExtensionImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicMethod");
            ArrayList arrayList = new ArrayList();
            Class cls = new Class[]{ILinkMicMessageBridge.class}[0];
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
            } while (i < 31);
            LJJIJ = new C21247817yj(ILinkMicMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
