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

@ProtoMessage("webcast.api.stamp.MicroappGroupProperty")
/* renamed from: X.0A66, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A66 implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("name")
    public final String a;

    @SerializedName("capacity")
    public final long b;

    @SerializedName("group_id")
    public final long c;

    @SerializedName("live_desc")
    public final String d;

    @SerializedName("live_desc_link_url")
    public final String e;
    public final transient ReflectiveFlexDataNode f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0A66)) {
            return false;
        }
        C0A66 c0a66 = (C0A66) obj;
        return Intrinsics.areEqual(this.a, c0a66.a) && this.b == c0a66.b && this.c == c0a66.c && Intrinsics.areEqual(this.d, c0a66.d) && Intrinsics.areEqual(this.e, c0a66.e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.b;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.c;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.d;
        int iHashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppGroupProperty(name=");
        sb.append(this.a);
        sb.append(", capacity=");
        sb.append(this.b);
        sb.append(", groupId=");
        sb.append(this.c);
        sb.append(", liveDesc=");
        sb.append(this.d);
        sb.append(", liveDescLinkUrl=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0A66() {
        this(null, 0L, 0L, null, null);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("name", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("capacity", 2, C0A2Z.LIZJ, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("group_id", 3, C260330A2a.LIZJ, null), new C21247917yk("live_desc_link_url", 4, c260390A2g, null), c21247917yk, new C21247917yk("live_desc", 5, c260390A2g, null), c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0A66.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.MicroappGroupProperty");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C0A66.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0A66(ProtoReader reader) {
        this(null, 0L, 0L, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    public C0A66(String str, long j, long j2, String str2, String str3) {
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = str2;
        this.e = str3;
        this.f = new ReflectiveFlexDataNode(this);
    }
}
