package com.bytedance.android.live.profit.privilege;

import X.C07WH;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2442809ax;
import X.C2524309o6;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class ProfitCheckConfig extends FlexModelBase<IProfitCheckConfig> implements IProfitCheckConfig, InterfaceC2508409lX, C07WH {
    public static final C2442809ax Companion = new Object() { // from class: X.09ax
    };
    public static final InterfaceC21248117ym<ProfitCheckConfig> META;
    public static final InterfaceC21252217zR meta_configs;
    public static final InterfaceC21252217zR meta_need_report;

    @SerializedName("configs")
    public final List<C2524309o6> configs;

    @SerializedName("need_report")
    public final boolean needReport;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfitCheckConfig(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public final boolean getNeedReport() {
        return ((Boolean) getDataNode().get(meta_need_report, Boolean.FALSE)).booleanValue();
    }

    public ProfitCheckConfig() {
        super(IProfitCheckConfig.class);
    }

    public final List<C2524309o6> getConfigs() {
        return (List) getDataNode().get(meta_configs, CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09ax] */
    static {
        C21247917yk c21247917yk = new C21247917yk("configs", 2, new C1607280rop(new C21247617yh("webcast.data.ProfitCheckConfig.ProfitReportConfig")), new AObjectS15S0000000_5(470));
        meta_configs = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("need_report", 1, C260360A2d.LIZJ, null);
        meta_need_report = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ProfitCheckConfig.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ProfitCheckConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(ProfitCheckConfig.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
