package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gameplay.cloudgaming.GetEnjoyCardInfoResponse.Data")
/* renamed from: X.09qB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2537209qB implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("has_bought")
    public Boolean a;

    @SerializedName("available_days")
    public Long b;

    @SerializedName("expire_time")
    public Long c;
    public final transient ReflectiveFlexDataNode d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2537209qB)) {
            return false;
        }
        C2537209qB c2537209qB = (C2537209qB) obj;
        return Intrinsics.areEqual(this.a, c2537209qB.a) && Intrinsics.areEqual(this.b, c2537209qB.b) && Intrinsics.areEqual(this.c, c2537209qB.c);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.c;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetEnjoyCardInfoResponse(hasBought=");
        sb.append(this.a);
        sb.append(", availableDays=");
        sb.append(this.b);
        sb.append(", expireTime=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2537209qB() {
        this(null, null, null);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("available_days", 2, C260330A2a.LIZJ, null), new C21247917yk("has_bought", 1, C260360A2d.LIZJ, null), new C21247917yk("expire_time", 3, C0A2Z.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2537209qB.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gameplay.cloudgaming.GetEnjoyCardInfoResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C2537209qB.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2537209qB(ProtoReader reader) {
        this(null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    public C2537209qB(Boolean bool, Long l, Long l2) {
        this.a = bool;
        this.b = l;
        this.c = l2;
        this.d = new ReflectiveFlexDataNode(this);
    }
}
