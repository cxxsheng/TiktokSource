package com.bytedance.android.livesdk.ktvapi.model.mv;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class GetMVListResponse implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("official_mv_list")
    public List<KtvMVInfo> b;

    @SerializedName("personal_mv_list")
    public List<KtvMVInfo> c;

    @SerializedName("min_cursor")
    public long d;

    @SerializedName("max_cursor")
    public long e;

    @SerializedName("has_more")
    public boolean f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final boolean getHasMore() {
        return this.f;
    }

    public final long getMaxCursor() {
        return this.e;
    }

    public final long getMinCursor() {
        return this.d;
    }

    public GetMVListResponse() {
        this(null, null, 0L, 0L, false);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("official_mv_list", 1, new C1607280rop(new C21247617yh("webcast.data.KTVMVInfo")), AFLambdaS301S0000000_5.get$arr$(1127));
        C21247917yk c21247917yk2 = new C21247917yk("personal_mv_list", 2, new C1607280rop(new C21247617yh("webcast.data.KTVMVInfo")), AFLambdaS301S0000000_5.get$arr$(1128));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, new C21247917yk("max_cursor", 4, c0a2z, null), c21247917yk, new C21247917yk("has_more", 5, C260360A2d.LIZJ, null), new C21247917yk("min_cursor", 3, c0a2z, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetMVListResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv_profit.GetMVListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(GetMVListResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetMVListResponse(ProtoReader reader) {
        this(null, null, 0L, 0L, false);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }

    public GetMVListResponse(List<KtvMVInfo> list, List<KtvMVInfo> list2, long j, long j2, boolean z) {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = list;
        this.c = list2;
        this.d = j;
        this.e = j2;
        this.f = z;
    }
}
