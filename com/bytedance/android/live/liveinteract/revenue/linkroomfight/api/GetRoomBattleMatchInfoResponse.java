package com.bytedance.android.live.liveinteract.revenue.linkroomfight.api;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2559309tk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.IGetRoomBattleMatchInfoResponse;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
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
public final class GetRoomBattleMatchInfoResponse extends FlexModelBase<IGetRoomBattleMatchInfoResponse> implements IGetRoomBattleMatchInfoResponse, InterfaceC2508409lX, C07WH {
    public static final C2559309tk Companion = new Object() { // from class: X.09tk
    };
    public static final InterfaceC21248117ym<GetRoomBattleMatchInfoResponse> META;
    public static final InterfaceC21252217zR meta_room_battle_match_content;
    public static final InterfaceC21252217zR meta_status;

    @SerializedName("status")
    public int infoStatus;

    @SerializedName("room_battle_match_content")
    public RoomBattleMatchContent matchContent;
    public NullableCachedModelProperty<RoomBattleMatchContent> matchContentDelegate;

    @Override // com.bytedance.android.livesdk.multilink.base.model.IGetRoomBattleMatchInfoResponse
    public int getInfoStatus() {
        return ((Integer) getDataNode().get(meta_status, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IGetRoomBattleMatchInfoResponse
    public RoomBattleMatchContent getMatchContent() {
        return this.matchContentDelegate.getValue();
    }

    public void setInfoStatus(int i) {
        getDataNode().set(meta_status, Integer.valueOf(i));
    }

    public void setMatchContent(RoomBattleMatchContent roomBattleMatchContent) {
        this.matchContentDelegate.setValue(roomBattleMatchContent);
    }

    public GetRoomBattleMatchInfoResponse() {
        super(IGetRoomBattleMatchInfoResponse.class);
        this.matchContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_battle_match_content, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09tk] */
    static {
        C21247917yk c21247917yk = new C21247917yk("status", 1, C260330A2a.LIZJ, null);
        meta_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room_battle_match_content", 2, new C21247617yh("webcast.api.linkmic_profit.RoomBattleMatchContent"), AFLambdaS301S0000000_5.get$arr$(637));
        meta_room_battle_match_content = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetRoomBattleMatchInfoResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.GetRoomBattleMatchInfoResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(GetRoomBattleMatchInfoResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetRoomBattleMatchInfoResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.matchContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_battle_match_content, null);
        getDataNode().initWith(reader, META);
    }
}
