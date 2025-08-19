package com.bytedance.android.live.network.response;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C262310A9q;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class PlayModeInfo implements InterfaceC2508409lX {
    public static final C262310A9q Companion = new C262310A9q();
    public static final InterfaceC21248117ym<PlayModeInfo> META;
    public static final InterfaceC21252217zR meta_guest_battle_info;
    public static final InterfaceC21252217zR meta_teamfight_info;

    @SerializedName("guest_battle_info")
    public IGuestBattleInfo _battleInfo;

    @SerializedName("teamfight_info")
    public ILinkMicTeamFightInfo _teamFightInfo;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayModeInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public static final Type meta_guest_battle_info$_anonymous_() {
        return C21247217yd.LIZJ(IGuestBattleInfo.class);
    }

    public static final Type meta_teamfight_info$_anonymous_$0() {
        return C21247217yd.LIZJ(ILinkMicTeamFightInfo.class);
    }

    public final IGuestBattleInfo getBattleInfo() {
        return this._battleInfo;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final ILinkMicTeamFightInfo getTeamFightInfo() {
        return this._teamFightInfo;
    }

    public final IGuestBattleInfo get_battleInfo() {
        return this._battleInfo;
    }

    public final ILinkMicTeamFightInfo get_teamFightInfo() {
        return this._teamFightInfo;
    }

    public final void setBattleInfo(IGuestBattleInfo iGuestBattleInfo) {
        this._battleInfo = iGuestBattleInfo;
    }

    public final void setTeamFightInfo(ILinkMicTeamFightInfo iLinkMicTeamFightInfo) {
        this._teamFightInfo = iLinkMicTeamFightInfo;
    }

    public final void set_battleInfo(IGuestBattleInfo iGuestBattleInfo) {
        this._battleInfo = iGuestBattleInfo;
    }

    public final void set_teamFightInfo(ILinkMicTeamFightInfo iLinkMicTeamFightInfo) {
        this._teamFightInfo = iLinkMicTeamFightInfo;
    }

    public PlayModeInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("guest_battle_info", 1, new C21247617yh("webcast.data.GuestBattleInfo"), new AObjectS15S0000000_5(4));
        meta_guest_battle_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("teamfight_info", 2, new C21247617yh("webcast.data.LinkmicTeamfightInfo"), new AObjectS15S0000000_5(5));
        meta_teamfight_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PlayModeInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.PlaymodeInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(PlayModeInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
