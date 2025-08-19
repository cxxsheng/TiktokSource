package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09uG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2562509uG implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("gift_id")
    public Long b;

    @SerializedName("gift_type")
    public Long c;

    @SerializedName("gift_name")
    public String d;

    @SerializedName("gift_diamond_count")
    public Long e;

    @SerializedName("icon")
    public String f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2562509uG(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2562509uG() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        Long l = this.b;
        int iHashCode4 = 0;
        if (l != null) {
            iHashCode = l.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        Long l2 = this.c;
        if (l2 != null) {
            iHashCode2 = l2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str = this.d;
        if (str != null) {
            iHashCode3 = str.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        Long l3 = this.e;
        if (l3 != null) {
            iHashCode4 = l3.hashCode();
        }
        return i3 + iHashCode4;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("gift_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("gift_type", 2, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("gift_name", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("gift_diamond_count", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("icon", 5, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk2, c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2562509uG.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RealTimeChorusGiftDetail");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C2562509uG.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C2562509uG.class, obj.getClass())) {
            return false;
        }
        C2562509uG c2562509uG = (C2562509uG) obj;
        if (!Intrinsics.areEqual(this.b, c2562509uG.b) || !Intrinsics.areEqual(this.c, c2562509uG.c) || !Intrinsics.areEqual(this.d, c2562509uG.d) || !Intrinsics.areEqual(this.e, c2562509uG.e)) {
            return false;
        }
        return true;
    }
}
