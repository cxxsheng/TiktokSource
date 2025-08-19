package com.bytedance.android.live.liveinteract.revenue.linkroomfight.api;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2558409tb;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.IRoomBattleMatchResponse;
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
public final class RoomBattleMatchResponse extends FlexModelBase<IRoomBattleMatchResponse> implements IRoomBattleMatchResponse, InterfaceC2508409lX, C07WH {
    public static final C2558409tb Companion = new Object() { // from class: X.09tb
    };
    public static final InterfaceC21248117ym<RoomBattleMatchResponse> META;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_status_content;

    @SerializedName("status")
    public int status;

    @SerializedName("status_content")
    public RoomBattleMatchStatusContent statusContent;
    public NullableCachedModelProperty<RoomBattleMatchStatusContent> statusContentDelegate;

    @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomBattleMatchResponse
    public int getStatus() {
        return ((Integer) getDataNode().get(meta_status, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomBattleMatchResponse
    public RoomBattleMatchStatusContent getStatusContent() {
        return this.statusContentDelegate.getValue();
    }

    public void setStatus(int i) {
        getDataNode().set(meta_status, Integer.valueOf(i));
    }

    public void setStatusContent(RoomBattleMatchStatusContent roomBattleMatchStatusContent) {
        this.statusContentDelegate.setValue(roomBattleMatchStatusContent);
    }

    public RoomBattleMatchResponse() {
        super(IRoomBattleMatchResponse.class);
        this.statusContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_status_content, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09tb] */
    static {
        C21247917yk c21247917yk = new C21247917yk("status", 1, C260330A2a.LIZJ, null);
        meta_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("status_content", 2, new C21247617yh("webcast.api.linkmic_profit.RoomBattleMatchStatusContent"), AFLambdaS301S0000000_5.get$arr$(649));
        meta_status_content = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomBattleMatchResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.RoomBattleMatchResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(RoomBattleMatchResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomBattleMatchResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.statusContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_status_content, null);
        getDataNode().initWith(reader, META);
    }
}
