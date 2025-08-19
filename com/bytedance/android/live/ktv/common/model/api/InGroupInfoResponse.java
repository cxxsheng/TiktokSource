package com.bytedance.android.live.ktv.common.model.api;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class InGroupInfoResponse implements InterfaceC2508409lX {
    public static final C21247717yi c;

    @SerializedName("group_data_map")
    public final Map<Long, GroupData> a;
    public final transient ReflectiveFlexDataNode b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InGroupInfoResponse) && Intrinsics.areEqual(this.a, ((InGroupInfoResponse) obj).a);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public final int hashCode() {
        Map<Long, GroupData> map = this.a;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InGroupInfoResponse(group_data_map=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<Long, GroupData> getGroup_data_map() {
        return this.a;
    }

    public InGroupInfoResponse() {
        this((Map<Long, GroupData>) null);
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("group_data_map", 1, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.api.linkmic_audience.InGroupDelegateResponse.GroupData")), AFLambdaS301S0000000_5.get$arr$(508))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InGroupInfoResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.InGroupDelegateResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(InGroupInfoResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public InGroupInfoResponse(Map<Long, GroupData> map) {
        this.a = map;
        this.b = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InGroupInfoResponse(ProtoReader reader) {
        this((Map<Long, GroupData>) null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, c);
    }
}
