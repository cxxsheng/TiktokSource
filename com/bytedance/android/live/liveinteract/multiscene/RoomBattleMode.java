package com.bytedance.android.live.liveinteract.multiscene;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2596609zl;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomBattleMode extends FlexModelBase<IRoomBattleMode> implements IRoomBattleMode, InterfaceC2508409lX, C07WH {
    public static final C2596609zl Companion = new C2596609zl();
    public static final InterfaceC21248117ym<RoomBattleMode> META;
    public static final InterfaceC21252217zR meta_room_battle_mode_type;
    public static final InterfaceC21252217zR meta_room_battle_theme_param;

    @SerializedName("room_battle_mode_type")
    public int roomBattleModeType;

    @SerializedName("room_battle_theme_param")
    public RoomBattleThemeParam roomBattleThemeParam;
    public NullableCachedModelProperty<RoomBattleThemeParam> roomBattleThemeParamDelegate;

    @Override // com.bytedance.android.live.liveinteract.multiscene.IRoomBattleMode
    public RoomBattleThemeParam getRoomBattleThemeParam() {
        return this.roomBattleThemeParamDelegate.getValue();
    }

    public void setRoomBattleModeType(int i) {
        getDataNode().set(meta_room_battle_mode_type, Integer.valueOf(i));
    }

    public void setRoomBattleThemeParam(RoomBattleThemeParam roomBattleThemeParam) {
        this.roomBattleThemeParamDelegate.setValue(roomBattleThemeParam);
    }

    public RoomBattleMode() {
        super(IRoomBattleMode.class);
        this.roomBattleThemeParamDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_battle_theme_param, null);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.IRoomBattleMode
    public int getRoomBattleModeType() {
        return ((Integer) getDataNode().get(meta_room_battle_mode_type, Integer.valueOf(RoomBattleModeType.UNKNOWN.getValue()))).intValue();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomBattleMode(roomBattleModeType=");
        sb.append(getRoomBattleModeType());
        sb.append(", roomBattleThemeParam=");
        sb.append(getRoomBattleThemeParam());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("room_battle_mode_type", 1, C260330A2a.LIZJ, null);
        meta_room_battle_mode_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room_battle_theme_param", 100, new C21247617yh("webcast.data.RoomBattleThemeParam"), AFLambdaS301S0000000_5.get$arr$(607));
        meta_room_battle_theme_param = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomBattleMode.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomBattleMode");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(RoomBattleMode.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomBattleMode(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.roomBattleThemeParamDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_battle_theme_param, null);
        getDataNode().initWith(reader, META);
    }
}
