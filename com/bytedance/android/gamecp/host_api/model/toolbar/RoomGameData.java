package com.bytedance.android.gamecp.host_api.model.toolbar;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2547209rn;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.RoomGameData")
/* loaded from: classes51.dex */
public final class RoomGameData implements InterfaceC2508409lX {
    public static final C2547209rn Companion = new Object() { // from class: X.09rn
    };
    public static final InterfaceC21248117ym<RoomGameData> META;
    public static final InterfaceC21252217zR meta_room_game_data_channel_config;

    @SerializedName("room_game_data_channel_config")
    public RoomGameDataChannelConfig _roomGameDataChannelConfig;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomGameData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final RoomGameDataChannelConfig getRoomGameDataChannelConfig() {
        return this._roomGameDataChannelConfig;
    }

    public final RoomGameDataChannelConfig get_roomGameDataChannelConfig() {
        return this._roomGameDataChannelConfig;
    }

    public final void setRoomGameDataChannelConfig(RoomGameDataChannelConfig roomGameDataChannelConfig) {
        this._roomGameDataChannelConfig = roomGameDataChannelConfig;
    }

    public final void set_roomGameDataChannelConfig(RoomGameDataChannelConfig roomGameDataChannelConfig) {
        this._roomGameDataChannelConfig = roomGameDataChannelConfig;
    }

    public RoomGameData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09rn] */
    static {
        C21247917yk c21247917yk = new C21247917yk("room_game_data_channel_config", 1, new C21247617yh("webcast.data.RoomGameDataChannelConfig"), AFLambdaS301S0000000_5.get$arr$(129));
        meta_room_game_data_channel_config = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomGameData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomGameData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(RoomGameData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
