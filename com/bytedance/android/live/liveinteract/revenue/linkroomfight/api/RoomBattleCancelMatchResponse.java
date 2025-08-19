package com.bytedance.android.live.liveinteract.revenue.linkroomfight.api;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2512409mB;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.IRoomBattleCancelMatchResponse;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomBattleCancelMatchResponse extends FlexModelBase<IRoomBattleCancelMatchResponse> implements IRoomBattleCancelMatchResponse, InterfaceC2508409lX, C07WH {
    public static final C2512409mB Companion = new Object() { // from class: X.09mB
    };
    public static final InterfaceC21248117ym<RoomBattleCancelMatchResponse> META;
    public static final InterfaceC21252217zR meta_matching_expected_time;

    @SerializedName("matching_expected_time")
    public long matchingExpectedTime;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomBattleCancelMatchResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomBattleCancelMatchResponse
    public long getMatchingExpectedTime() {
        return ((Long) getDataNode().get(meta_matching_expected_time, 0L)).longValue();
    }

    public void setMatchingExpectedTime(long j) {
        getDataNode().set(meta_matching_expected_time, Long.valueOf(j));
    }

    public RoomBattleCancelMatchResponse() {
        super(IRoomBattleCancelMatchResponse.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09mB] */
    static {
        C21247917yk c21247917yk = new C21247917yk("matching_expected_time", 1, C0A2Z.LIZJ, null);
        meta_matching_expected_time = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomBattleCancelMatchResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.RoomBattleCancelMatchResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(RoomBattleCancelMatchResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
