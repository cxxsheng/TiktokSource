package com.bytedance.android.live.network.response;

import X.C0A2Z;
import X.C0AIN;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C21248617yr;
import X.C2592609z7;
import X.C260330A2a;
import X.C264680AIt;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.Linkmic2DAvatar;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class EnterRoomInfoResult implements InterfaceC2508409lX {
    public static final C0AIN Companion = new C0AIN();
    public static final InterfaceC21248117ym<EnterRoomInfoResult> META;
    public static final InterfaceC21252217zR meta_client_ui_info;
    public static final InterfaceC21252217zR meta_play_mode_info_v2;
    public static final InterfaceC21252217zR meta_play_modes;
    public static final InterfaceC21252217zR meta_playmode_info;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_ui_layout;
    public static final InterfaceC21252217zR meta_user;

    @SerializedName("client_ui_info")
    public ClientUIInfo _clientUIInfo;

    @SerializedName("play_mode_info_v2")
    public LinkmicPlayModeInfo _linkmicPlayModeInfo;

    @SerializedName("user")
    public List<? extends IAnchorLinkUserBridge> _mAnchorLinkUser;

    @SerializedName("playmode_info")
    public PlayModeInfo _playModeInfo;

    @SerializedName("play_modes")
    public List<Integer> _playModes;

    @SerializedName("room_id")
    public long _roomId;

    @SerializedName(Scene.SCENE_SERVICE)
    public int _scene;

    @SerializedName("ui_layout")
    public int _uiLayout;
    public transient FlexDataNode dataNode;
    public List<? extends ILinkPlayerInfoBridge> mPlayerInfo;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnterRoomInfoResult(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._mAnchorLinkUser == null) {
            this._mAnchorLinkUser = new ArrayList();
        }
        if (this._playModes == null) {
            this._playModes = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public static final Type meta_user$_anonymous_() {
        return C21247217yd.LIZJ(IAnchorLinkUserBridge.class);
    }

    public final ClientUIInfo getClientUIInfo() {
        return this._clientUIInfo;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final LinkmicPlayModeInfo getLinkmicPlayModeInfo() {
        return this._linkmicPlayModeInfo;
    }

    public final List<IAnchorLinkUserBridge> getMAnchorLinkUser() {
        return this._mAnchorLinkUser;
    }

    public final PlayModeInfo getPlayModeInfo() {
        return this._playModeInfo;
    }

    public final List<Integer> getPlayModes() {
        return this._playModes;
    }

    public final long getRoomId() {
        return this._roomId;
    }

    public final int getScene() {
        return this._scene;
    }

    public final int getUiLayout() {
        return this._uiLayout;
    }

    public final ClientUIInfo get_clientUIInfo() {
        return this._clientUIInfo;
    }

    public final LinkmicPlayModeInfo get_linkmicPlayModeInfo() {
        return this._linkmicPlayModeInfo;
    }

    public final List<IAnchorLinkUserBridge> get_mAnchorLinkUser() {
        return this._mAnchorLinkUser;
    }

    public final PlayModeInfo get_playModeInfo() {
        return this._playModeInfo;
    }

    public final List<Integer> get_playModes() {
        return this._playModes;
    }

    public final long get_roomId() {
        return this._roomId;
    }

    public final int get_scene() {
        return this._scene;
    }

    public final int get_uiLayout() {
        return this._uiLayout;
    }

    public final void setClientUIInfo(ClientUIInfo clientUIInfo) {
        this._clientUIInfo = clientUIInfo;
    }

    public final void setLinkmicPlayModeInfo(LinkmicPlayModeInfo linkmicPlayModeInfo) {
        this._linkmicPlayModeInfo = linkmicPlayModeInfo;
    }

    public final void setMAnchorLinkUser(List<? extends IAnchorLinkUserBridge> list) {
        this._mAnchorLinkUser = list;
    }

    public final void setPlayModeInfo(PlayModeInfo playModeInfo) {
        this._playModeInfo = playModeInfo;
    }

    public final void setPlayModes(List<Integer> list) {
        this._playModes = list;
    }

    public final void setRoomId(long j) {
        this._roomId = j;
    }

    public final void setScene(int i) {
        this._scene = i;
    }

    public final void setUiLayout(int i) {
        this._uiLayout = i;
    }

    public final void set_clientUIInfo(ClientUIInfo clientUIInfo) {
        this._clientUIInfo = clientUIInfo;
    }

    public final void set_linkmicPlayModeInfo(LinkmicPlayModeInfo linkmicPlayModeInfo) {
        this._linkmicPlayModeInfo = linkmicPlayModeInfo;
    }

    public final void set_mAnchorLinkUser(List<? extends IAnchorLinkUserBridge> list) {
        this._mAnchorLinkUser = list;
    }

    public final void set_playModeInfo(PlayModeInfo playModeInfo) {
        this._playModeInfo = playModeInfo;
    }

    public final void set_playModes(List<Integer> list) {
        this._playModes = list;
    }

    public final void set_roomId(long j) {
        this._roomId = j;
    }

    public final void set_scene(int i) {
        this._scene = i;
    }

    public final void set_uiLayout(int i) {
        this._uiLayout = i;
    }

    public final List<ILinkPlayerInfoBridge> getMPlayerInfo() {
        return this.mPlayerInfo;
    }

    public static final Type meta_client_ui_info$_anonymous_$3() {
        ClientUIInfo.Companion.getClass();
        return C264680AIt.LJII;
    }

    public static final Type meta_play_mode_info_v2$_anonymous_$2() {
        LinkmicPlayModeInfo.Companion.getClass();
        return C2592609z7.LJIILIIL;
    }

    public static final Type meta_playmode_info$_anonymous_$1() {
        PlayModeInfo.Companion.getClass();
        return PlayModeInfo.META;
    }

    public EnterRoomInfoResult() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user", 1, new C1607280rop(new C21247617yh("webcast.data.ListUser")), new AObjectS15S0000000_5(0));
        meta_user = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(Scene.SCENE_SERVICE, 2, c260330A2a, null);
        meta_scene = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("ui_layout", 3, c260330A2a, null);
        meta_ui_layout = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("play_modes", 4, new C1607280rop(c260330A2a), null);
        meta_play_modes = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("room_id", 5, C0A2Z.LIZJ, null);
        meta_room_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("playmode_info", 7, new C21247617yh("webcast.api.linkmic_audience.PlaymodeInfo"), new AObjectS15S0000000_5(1));
        meta_playmode_info = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("play_mode_info_v2", 9, new C21247617yh("webcast.data.LinkmicPlayModeInfo"), new AObjectS15S0000000_5(2));
        meta_play_mode_info_v2 = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("client_ui_info", 10, new C21247617yh("webcast.data.ClientUIInfo"), new AObjectS15S0000000_5(3));
        meta_client_ui_info = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk8, c21247917yk4, c21247917yk3, c21247917yk6, c21247917yk, c21247917yk7, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EnterRoomInfoResult.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.EnterInfoResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(EnterRoomInfoResult.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void convertLinkPlayerInfo() {
        ArrayList arrayList;
        boolean z;
        IListUserContentBridge content;
        long selfDisciplineDurationTime;
        long selfDisciplineTargetDuration;
        int themedCompetitionRole;
        IListUserLinkMicAudienceContentBridge linkMicAudienceContent;
        IListUserLinkMicAudienceContentBridge linkMicAudienceContent2;
        IListUserLinkMicAudienceContentBridge linkMicAudienceContent3;
        IListUserLinkMicAudienceContentBridge linkMicAudienceContent4;
        IListUserLinkMicAudienceContentBridge linkMicAudienceContent5;
        IListUserLinkMicAudienceContentBridge linkMicAudienceContent6;
        IListUserContentBridge content2;
        IListUserContentBridge content3;
        IListUserLinkMicAudienceContentBridge linkMicAudienceContent7;
        List<IAnchorLinkUserBridge> mAnchorLinkUser = getMAnchorLinkUser();
        if (mAnchorLinkUser != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mAnchorLinkUser, 10));
            for (IAnchorLinkUserBridge linkUser : mAnchorLinkUser) {
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) C21248617yr.LIZLLL(ILinkPlayerInfoBridge.class);
                Intrinsics.checkNotNullParameter(iLinkPlayerInfoBridge, "<this>");
                Intrinsics.checkNotNullParameter(linkUser, "linkUser");
                iLinkPlayerInfoBridge.setUser(linkUser.getUser());
                iLinkPlayerInfoBridge.setKSongUid(linkUser.getKSongUid());
                String linkMicIdStr = linkUser.getLinkMicIdStr();
                String str = "";
                if (linkMicIdStr == null) {
                    linkMicIdStr = "";
                }
                iLinkPlayerInfoBridge.setInteractId(linkMicIdStr);
                String linkMicUniqueIdStr = linkUser.getLinkMicUniqueIdStr();
                if (linkMicUniqueIdStr != null) {
                    str = linkMicUniqueIdStr;
                }
                iLinkPlayerInfoBridge.setLinkMicUniqueIdStr(str);
                iLinkPlayerInfoBridge.setLinkStatus(linkUser.getStatus());
                iLinkPlayerInfoBridge.setUserPositionFlex(linkUser.getUserPosition());
                iLinkPlayerInfoBridge.setSilenceStatus(linkUser.getSilenceStatus());
                iLinkPlayerInfoBridge.setModifyTime(linkUser.getModifyTime());
                iLinkPlayerInfoBridge.setRoleType(linkUser.getRoleType());
                iLinkPlayerInfoBridge.setLinkType(linkUser.getLinkType());
                iLinkPlayerInfoBridge.setMediaType(linkUser.getLinkType());
                boolean z2 = true;
                int aiGuestType = 0;
                if (linkUser.isBackground() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                iLinkPlayerInfoBridge.setBackground(z);
                Linkmic2DAvatar linkmic2DAvatar = null;
                if (linkUser.getContent() == null || (content2 = linkUser.getContent()) == null || content2.getLinkMicAudienceContent() == null || (content3 = linkUser.getContent()) == null || (linkMicAudienceContent7 = content3.getLinkMicAudienceContent()) == null || !linkMicAudienceContent7.isEnlarged()) {
                    z2 = false;
                }
                iLinkPlayerInfoBridge.setEnlarged(z2);
                IListUserContentBridge content4 = linkUser.getContent();
                if (content4 != null && (linkMicAudienceContent6 = content4.getLinkMicAudienceContent()) != null) {
                    linkmic2DAvatar = linkMicAudienceContent6.getLinkmic2DAvatar();
                }
                iLinkPlayerInfoBridge.setLinkmic2DAvatar(linkmic2DAvatar);
                if (linkUser.getContent() != null && (content = linkUser.getContent()) != null && content.getLinkMicAudienceContent() != null) {
                    IListUserContentBridge content5 = linkUser.getContent();
                    long chorusGuestStatus = 0;
                    if (content5 != null && (linkMicAudienceContent5 = content5.getLinkMicAudienceContent()) != null) {
                        selfDisciplineDurationTime = linkMicAudienceContent5.getSelfDisciplineDurationTime();
                    } else {
                        selfDisciplineDurationTime = 0;
                    }
                    iLinkPlayerInfoBridge.setSelfDisciplineDuration(selfDisciplineDurationTime);
                    IListUserContentBridge content6 = linkUser.getContent();
                    if (content6 != null && (linkMicAudienceContent4 = content6.getLinkMicAudienceContent()) != null) {
                        selfDisciplineTargetDuration = linkMicAudienceContent4.getSelfDisciplineTargetDuration();
                    } else {
                        selfDisciplineTargetDuration = 0;
                    }
                    iLinkPlayerInfoBridge.setSelfDisciplineTargetDuration(selfDisciplineTargetDuration);
                    IListUserContentBridge content7 = linkUser.getContent();
                    if (content7 != null && (linkMicAudienceContent3 = content7.getLinkMicAudienceContent()) != null) {
                        themedCompetitionRole = linkMicAudienceContent3.getThemedCompetitionRole();
                    } else {
                        themedCompetitionRole = 0;
                    }
                    iLinkPlayerInfoBridge.setThemedCompetitionRole(themedCompetitionRole);
                    IListUserContentBridge content8 = linkUser.getContent();
                    if (content8 != null && (linkMicAudienceContent2 = content8.getLinkMicAudienceContent()) != null) {
                        chorusGuestStatus = linkMicAudienceContent2.getChorusGuestStatus();
                    }
                    iLinkPlayerInfoBridge.setChorusGuestStatus(chorusGuestStatus);
                    IListUserContentBridge content9 = linkUser.getContent();
                    if (content9 != null && (linkMicAudienceContent = content9.getLinkMicAudienceContent()) != null) {
                        aiGuestType = linkMicAudienceContent.getAiGuestType();
                    }
                    iLinkPlayerInfoBridge.setAiGuestType(aiGuestType);
                }
                iLinkPlayerInfoBridge.setMediaType(iLinkPlayerInfoBridge.getLinkType());
                arrayList.add(iLinkPlayerInfoBridge);
            }
        } else {
            arrayList = new ArrayList();
        }
        this.mPlayerInfo = arrayList;
    }

    public final void setMPlayerInfo(List<? extends ILinkPlayerInfoBridge> list) {
        this.mPlayerInfo = list;
    }
}
