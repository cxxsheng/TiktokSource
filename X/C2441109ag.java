package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.official_channel.GrabMicShowResponse.Data")
/* renamed from: X.09ag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2441109ag implements InterfaceC2508409lX {
    public static final C21247717yi c;

    @SerializedName("status")
    public final long a;
    public final transient ReflectiveFlexDataNode b;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2441109ag) {
            return CheckNpe.checkEqual(((C2441109ag) obj).LIZ(), LIZ());
        }
        return false;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GrabMicShowData:%s", LIZ());
    }

    public final long getStatus() {
        return this.a;
    }

    public C2441109ag() {
        this(0L);
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("status", 1, C0A2Z.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2441109ag.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.official_channel.GrabMicShowResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(C2441109ag.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public C2441109ag(long j) {
        this.a = j;
        this.b = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2441109ag(ProtoReader reader) {
        this(0L);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, c);
    }
}
