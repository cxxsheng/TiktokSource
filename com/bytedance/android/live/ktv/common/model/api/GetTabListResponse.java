package com.bytedance.android.live.ktv.common.model.api;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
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
public final class GetTabListResponse implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("tabs")
    public List<PlaylistLabel> a;

    @SerializedName("default_tab")
    public final String b;

    @SerializedName("default_first_level_tab")
    public final int c;
    public final transient ReflectiveFlexDataNode d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetTabListResponse)) {
            return false;
        }
        GetTabListResponse getTabListResponse = (GetTabListResponse) obj;
        return Intrinsics.areEqual(this.a, getTabListResponse.a) && Intrinsics.areEqual(this.b, getTabListResponse.b) && this.c == getTabListResponse.c;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public final int hashCode() {
        List<PlaylistLabel> list = this.a;
        return ((((list == null ? 0 : list.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetTabListResponse(labels=");
        sb.append(this.a);
        sb.append(", defaultTab=");
        sb.append(this.b);
        sb.append(", firstLevelTab=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDefaultTab() {
        return this.b;
    }

    public final int getFirstLevelTab() {
        return this.c;
    }

    public final List<PlaylistLabel> getLabels() {
        return this.a;
    }

    public GetTabListResponse() {
        this(null, "", 0);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("tabs", 1, new C1607280rop(new C21247617yh("webcast.api.ktv.PlaylistTab")), AFLambdaS301S0000000_5.get$arr$(501)), new C21247917yk("default_tab", 2, C260390A2g.LIZJ, null), new C21247917yk("default_first_level_tab", 3, C260330A2a.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetTabListResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.GetTabListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(GetTabListResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetTabListResponse(ProtoReader reader) {
        this(null, "", 0);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    public GetTabListResponse(List<PlaylistLabel> list, String defaultTab, int i) {
        Intrinsics.checkNotNullParameter(defaultTab, "defaultTab");
        this.a = list;
        this.b = defaultTab;
        this.c = i;
        this.d = new ReflectiveFlexDataNode(this);
    }
}
