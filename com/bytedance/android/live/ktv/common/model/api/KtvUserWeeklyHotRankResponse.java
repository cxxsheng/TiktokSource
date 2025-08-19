package com.bytedance.android.live.ktv.common.model.api;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class KtvUserWeeklyHotRankResponse implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("rank")
    public final int a;

    @SerializedName("hot")
    public final long b;
    public final transient ReflectiveFlexDataNode c;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.a), Long.valueOf(this.b)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof KtvUserWeeklyHotRankResponse) {
            return CheckNpe.checkEqual(((KtvUserWeeklyHotRankResponse) obj).LIZ(), LIZ());
        }
        return false;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KtvUserWeeklyHotRankResponse:%s,%s", LIZ());
    }

    public final int getRank() {
        return this.a;
    }

    public KtvUserWeeklyHotRankResponse() {
        this(0, 0L);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("rank", 1, C260330A2a.LIZJ, null), new C21247917yk("hot", 2, C0A2Z.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvUserWeeklyHotRankResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.GetKtvUserWeeklyHotRankPosResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(KtvUserWeeklyHotRankResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvUserWeeklyHotRankResponse(ProtoReader reader) {
        this(0, 0L);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    public KtvUserWeeklyHotRankResponse(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new ReflectiveFlexDataNode(this);
    }
}
