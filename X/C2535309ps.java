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

@ProtoMessage("webcast.gameplay.chronos.ModifyUserFreeTimeResponse.Data")
/* renamed from: X.09ps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2535309ps implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("code")
    public Integer a;

    @SerializedName("remain_free_time")
    public Long b;
    public final transient ReflectiveFlexDataNode c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2535309ps)) {
            return false;
        }
        C2535309ps c2535309ps = (C2535309ps) obj;
        return Intrinsics.areEqual(this.a, c2535309ps.a) && Intrinsics.areEqual(this.b, c2535309ps.b);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ModifyUserFreeTimeResponse(code=");
        sb.append(this.a);
        sb.append(", remainFreeTime=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2535309ps() {
        this(null, null);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("code", 2, C260330A2a.LIZJ, null), new C21247917yk("remain_free_time", 1, C0A2Z.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2535309ps.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gameplay.chronos.ModifyUserFreeTimeResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(C2535309ps.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2535309ps(ProtoReader reader) {
        this(null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    public C2535309ps(Integer num, Long l) {
        this.a = num;
        this.b = l;
        this.c = new ReflectiveFlexDataNode(this);
    }
}
