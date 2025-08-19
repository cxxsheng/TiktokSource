package com.bytedance.android.live.soloktv.model;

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
public final class GetKaraokeBgMVListResponse implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("mv_list")
    public List<KtvMVInfo> b;

    @SerializedName("has_more")
    public boolean c;

    @SerializedName("min_cursor")
    public long d;

    @SerializedName("max_cursor")
    public long e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetKaraokeBgMVListResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
        if (this.b == null) {
            this.b = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final boolean getHasMore() {
        return this.c;
    }

    public final long getMaxCursor() {
        return this.e;
    }

    public final long getMinCursor() {
        return this.d;
    }

    public GetKaraokeBgMVListResponse() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("mv_list", 1, new C1607280rop(new C21247617yh("webcast.data.KTVMVInfo")), AFLambdaS301S0000000_5.get$arr$(687));
        C21247917yk c21247917yk2 = new C21247917yk("has_more", 2, C260360A2d.LIZJ, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("max_cursor", 4, c0a2z, null), c21247917yk2, new C21247917yk("min_cursor", 3, c0a2z, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetKaraokeBgMVListResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv_profit.GetKaraokeBgMVListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(GetKaraokeBgMVListResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
