package com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.api;

import X.C07WH;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2449909c6;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.ISelfDisciplinePunchInfoResponse;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class SelfDisciplinePunchInfoResponse extends FlexModelBase<ISelfDisciplinePunchInfoResponse> implements ISelfDisciplinePunchInfoResponse, InterfaceC2508409lX, C07WH {
    public static final C2449909c6 Companion = new Object() { // from class: X.09c6
    };
    public static final InterfaceC21248117ym<SelfDisciplinePunchInfoResponse> META;
    public static final InterfaceC21252217zR meta_puch_infos;

    @SerializedName("puch_infos")
    public List<PunchInfo> punchInfos;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelfDisciplinePunchInfoResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ISelfDisciplinePunchInfoResponse
    public List<PunchInfo> getPunchInfos() {
        return (List) getDataNode().get(meta_puch_infos, new ArrayList());
    }

    public void setPunchInfos(List<PunchInfo> list) {
        getDataNode().set(meta_puch_infos, list);
    }

    public SelfDisciplinePunchInfoResponse() {
        super(ISelfDisciplinePunchInfoResponse.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09c6] */
    static {
        C21247917yk c21247917yk = new C21247917yk("puch_infos", 1, new C1607280rop(new C21247617yh("webcast.api.linkmic_profit.PunchInfo")), AFLambdaS301S0000000_5.get$arr$(657));
        meta_puch_infos = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SelfDisciplinePunchInfoResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.GetSelfDisciplinePunchInfoResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(SelfDisciplinePunchInfoResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
