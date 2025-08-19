package com.bytedance.android.live.ktv.common.model.api;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2577209wd;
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
public final class SearchFingerprintResponse implements InterfaceC2508409lX {
    public static final C21247717yi c;

    @SerializedName("search_result")
    public final List<C2577209wd> a;
    public final transient ReflectiveFlexDataNode b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SearchFingerprintResponse) && Intrinsics.areEqual(this.a, ((SearchFingerprintResponse) obj).a);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public final int hashCode() {
        List<C2577209wd> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchFingerprintResponse(searchResult=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C2577209wd> LIZ() {
        return this.a;
    }

    public SearchFingerprintResponse() {
        this((List<C2577209wd>) null);
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("search_result", 1, new C1607280rop(new C21247617yh("webcast.api.ktv.SearchFingerprintResponse.SearchFingerprintResult")), AFLambdaS301S0000000_5.get$arr$(529))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SearchFingerprintResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.SearchFingerprintResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(SearchFingerprintResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public SearchFingerprintResponse(List<C2577209wd> list) {
        this.a = list;
        this.b = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchFingerprintResponse(ProtoReader reader) {
        this((List<C2577209wd>) null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, c);
    }
}
