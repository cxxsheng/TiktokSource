package com.bytedance.android.live.liveinteract.revenue.linkroomfight.api;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2533609pb;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.IRoomBattleMatchReserveResponse;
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
public final class RoomBattleMatchReserveResponse extends FlexModelBase<IRoomBattleMatchReserveResponse> implements IRoomBattleMatchReserveResponse, InterfaceC2508409lX, C07WH {
    public static final C2533609pb Companion = new Object() { // from class: X.09pb
    };
    public static final InterfaceC21248117ym<RoomBattleMatchReserveResponse> META;
    public static final InterfaceC21252217zR meta_left_effective_text;

    @SerializedName("left_effective_text")
    public String leftEffectiveText;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomBattleMatchReserveResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomBattleMatchReserveResponse
    public String getLeftEffectiveText() {
        return (String) getDataNode().get(meta_left_effective_text, null);
    }

    public void setLeftEffectiveText(String str) {
        getDataNode().set(meta_left_effective_text, str);
    }

    public RoomBattleMatchReserveResponse() {
        super(IRoomBattleMatchReserveResponse.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09pb] */
    static {
        C21247917yk c21247917yk = new C21247917yk("left_effective_text", 1, C260390A2g.LIZJ, null);
        meta_left_effective_text = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomBattleMatchReserveResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.RoomBattleMatchReserveResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(RoomBattleMatchReserveResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
