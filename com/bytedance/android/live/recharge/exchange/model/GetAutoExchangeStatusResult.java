package com.bytedance.android.live.recharge.exchange.model;

import X.C07WH;
import X.C1615490s24;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public final class GetAutoExchangeStatusResult extends FlexModelBase<IGetAutoExchangeStatusResult> implements IGetAutoExchangeStatusResult, InterfaceC2508409lX, C07WH {
    public static final C1615490s24 Companion = new Object() { // from class: X.0s24
    };
    public static final InterfaceC21248117ym<GetAutoExchangeStatusResult> META;
    public static final InterfaceC21252217zR meta_status;

    @SerializedName("status")
    public int switchStatus;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetAutoExchangeStatusResult(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public void setSwitchStatus(int i) {
        getDataNode().set(meta_status, Integer.valueOf(i));
    }

    public GetAutoExchangeStatusResult() {
        super(IGetAutoExchangeStatusResult.class);
    }

    @Override // com.bytedance.android.live.recharge.exchange.model.IGetAutoExchangeStatusResult
    public int getSwitchStatus() {
        return ((Integer) getDataNode().get(meta_status, Integer.valueOf(AutoExchangeStatus.UnSync.getValue()))).intValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0s24] */
    static {
        C21247917yk c21247917yk = new C21247917yk("status", 1, C260330A2a.LIZJ, null);
        meta_status = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetAutoExchangeStatusResult.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.growth.taskcenter.GetAutoExchangeStatusResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(GetAutoExchangeStatusResult.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
