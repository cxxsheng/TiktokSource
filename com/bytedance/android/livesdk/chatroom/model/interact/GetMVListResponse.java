package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2570209vV;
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
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.linkmic_profit.GetMVListResponse.ResponseData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class GetMVListResponse extends FlexModelBase<IGetMVListResponse> implements IGetMVListResponse, InterfaceC2508409lX, C07WH {
    public static final C2570209vV Companion = new C2570209vV();
    public static final InterfaceC21248117ym<GetMVListResponse> META;
    public static final InterfaceC21252217zR meta_mv_list;

    @SerializedName("mv_list")
    public final List<IOrderSingMVInfo> mvList;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetMVListResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public GetMVListResponse() {
        super(IGetMVListResponse.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGetMVListResponse
    public List<IOrderSingMVInfo> getMvList() {
        return (List) getDataNode().get(meta_mv_list, CollectionsKt__CollectionsKt.emptyList());
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("mv_list", 1, new C1607280rop(new C21247617yh("webcast.data.OrderSingMVInfo")), AFLambdaS301S0000000_5.get$arr$(887));
        meta_mv_list = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetMVListResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.GetMVListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(GetMVListResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
