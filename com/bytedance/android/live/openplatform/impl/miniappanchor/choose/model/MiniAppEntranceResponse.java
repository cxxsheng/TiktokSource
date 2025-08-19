package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model;

import X.C0A66;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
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

@ProtoMessage("webcast.api.stamp.MicroappInteractEntranceResponse.Data")
/* loaded from: classes51.dex */
public final class MiniAppEntranceResponse implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("entrance_list")
    public final List<MiniAppEntranceCell> a;

    @SerializedName("banner")
    public final List<MiniAppBanner> b;

    @SerializedName("group_properties")
    public final List<C0A66> c;

    @SerializedName("no_update")
    public final boolean d;

    @SerializedName("hash")
    public final String e;
    public final transient ReflectiveFlexDataNode f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiniAppEntranceResponse)) {
            return false;
        }
        MiniAppEntranceResponse miniAppEntranceResponse = (MiniAppEntranceResponse) obj;
        return Intrinsics.areEqual(this.a, miniAppEntranceResponse.a) && Intrinsics.areEqual(this.b, miniAppEntranceResponse.b) && Intrinsics.areEqual(this.c, miniAppEntranceResponse.c) && this.d == miniAppEntranceResponse.d && Intrinsics.areEqual(this.e, miniAppEntranceResponse.e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public final int hashCode() {
        List<MiniAppEntranceCell> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<MiniAppBanner> list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C0A66> list3 = this.c;
        int iHashCode3 = (((iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31) + (this.d ? 1231 : 1237)) * 31;
        String str = this.e;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppEntranceResponse(entranceList=");
        sb.append(this.a);
        sb.append(", bannerList=");
        sb.append(this.b);
        sb.append(", groupPropertyList=");
        sb.append(this.c);
        sb.append(", noUpdate=");
        sb.append(this.d);
        sb.append(", hash=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<MiniAppBanner> getBannerList() {
        return this.b;
    }

    public MiniAppEntranceResponse() {
        this(null, null, null, false, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("entrance_list", 1, new C1607280rop(new C21247617yh("webcast.api.stamp.MicroappInteractEntranceCell")), AFLambdaS301S0000000_5.get$arr$(667));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("group_properties", 2, new C1607280rop(new C21247617yh("webcast.api.stamp.MicroappGroupProperty")), AFLambdaS301S0000000_5.get$arr$(668)), new C21247917yk("banner", 6, new C1607280rop(new C21247617yh("webcast.api.stamp.MicroappBanner")), AFLambdaS301S0000000_5.get$arr$(666)), c21247917yk, new C21247917yk("no_update", 3, C260360A2d.LIZJ, null), new C21247917yk("hash", 4, C260390A2g.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MiniAppEntranceResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.MicroappInteractEntranceResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(MiniAppEntranceResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MiniAppEntranceResponse(ProtoReader reader) {
        this(null, null, null, false, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    public MiniAppEntranceResponse(List<MiniAppEntranceCell> list, List<MiniAppBanner> list2, List<C0A66> list3, boolean z, String str) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = z;
        this.e = str;
        this.f = new ReflectiveFlexDataNode(this);
    }
}
