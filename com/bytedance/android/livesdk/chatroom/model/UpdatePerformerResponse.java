package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2474809g7;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.linkmic_profit.ThemedCompetitionUpdatePerformerResponse.ResponseData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class UpdatePerformerResponse extends FlexModelBase<IUpdatePerformerResponse> implements IUpdatePerformerResponse, InterfaceC2508409lX, C07WH {
    public static final C2474809g7 Companion = new Object() { // from class: X.09g7
    };
    public static final InterfaceC21248117ym<UpdatePerformerResponse> META;
    public static final InterfaceC21252217zR meta_perform_start_timestamp_ms;

    @SerializedName("perform_start_timestamp_ms")
    public Long performStartTime;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UpdatePerformerResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUpdatePerformerResponse
    public Long getPerformStartTime() {
        return (Long) getDataNode().get(meta_perform_start_timestamp_ms, 0L);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUpdatePerformerResponse
    public void setPerformStartTime(Long l) {
        getDataNode().set(meta_perform_start_timestamp_ms, l);
    }

    public UpdatePerformerResponse() {
        super(IUpdatePerformerResponse.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09g7] */
    static {
        C21247917yk c21247917yk = new C21247917yk("perform_start_timestamp_ms", 1, C0A2Z.LIZJ, null);
        meta_perform_start_timestamp_ms = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(UpdatePerformerResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.ThemedCompetitionUpdatePerformerResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(UpdatePerformerResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
