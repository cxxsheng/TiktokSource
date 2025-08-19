package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2442209ar;
import X.C260360A2d;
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
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.linkmic_audience.GetLatestInteractResponse.ResponseData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class GetLatestInteractResponse extends FlexModelBase<IGetLatestInteractResponse> implements IGetLatestInteractResponse, InterfaceC2508409lX, C07WH {
    public static final C2442209ar Companion = new C2442209ar();
    public static final InterfaceC21248117ym<GetLatestInteractResponse> META;
    public static final InterfaceC21252217zR meta_latest_map;

    @SerializedName("latest_map")
    public Map<Long, Boolean> latestMap;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetLatestInteractResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public void setLatestMap(Map<Long, Boolean> map) {
        getDataNode().set(meta_latest_map, map);
    }

    public GetLatestInteractResponse() {
        super(IGetLatestInteractResponse.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGetLatestInteractResponse
    public Map<Long, Boolean> getLatestMap() {
        return (Map) getDataNode().get(meta_latest_map, new LinkedHashMap());
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("latest_map", 1, new C1607300ror(C0A2Z.LIZJ, C260360A2d.LIZJ), null);
        meta_latest_map = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetLatestInteractResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GetLatestInteractResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(GetLatestInteractResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
