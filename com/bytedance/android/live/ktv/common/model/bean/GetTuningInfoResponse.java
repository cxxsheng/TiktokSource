package com.bytedance.android.live.ktv.common.model.bean;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class GetTuningInfoResponse implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("effect_list")
    public final List<TuningEffectItem> a;

    @SerializedName("default_item_name")
    public final String b;
    public final transient ReflectiveFlexDataNode c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetTuningInfoResponse)) {
            return false;
        }
        GetTuningInfoResponse getTuningInfoResponse = (GetTuningInfoResponse) obj;
        return Intrinsics.areEqual(this.a, getTuningInfoResponse.a) && Intrinsics.areEqual(this.b, getTuningInfoResponse.b);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public final int hashCode() {
        List<TuningEffectItem> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetTuningInfoResponse(tuningEffectList=");
        sb.append(this.a);
        sb.append(", defaultItemName=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDefaultItemName() {
        return this.b;
    }

    public final List<TuningEffectItem> getTuningEffectList() {
        return this.a;
    }

    public GetTuningInfoResponse() {
        this(new ArrayList(), "");
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("default_item_name", 2, C260390A2g.LIZJ, null), new C21247917yk("effect_list", 1, new C1607280rop(new C21247617yh("webcast.api.ktv.GetTuningInfoResponse.EffectItem")), AFLambdaS301S0000000_5.get$arr$(538))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetTuningInfoResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.GetTuningInfoResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(GetTuningInfoResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetTuningInfoResponse(ProtoReader reader) {
        this(new ArrayList(), "");
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    public GetTuningInfoResponse(List<TuningEffectItem> list, String str) {
        this.a = list;
        this.b = str;
        this.c = new ReflectiveFlexDataNode(this);
    }
}
