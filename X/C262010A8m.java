package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A8m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262010A8m implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("room_id")
    public Long b;

    @SerializedName("anchor_id")
    public Long c;

    @SerializedName("anchor_open_id")
    public String d;

    @SerializedName("show_users")
    public List<C2519009nF> e;

    @SerializedName("desc")
    public String f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C262010A8m(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
        if (this.e == null) {
            this.e = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C262010A8m() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        Long l = this.b;
        int iHashCode5 = 0;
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
        List<C2519009nF> list = this.e;
        if (list != null) {
            iHashCode4 = list.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        String str2 = this.f;
        if (str2 != null) {
            iHashCode5 = str2.hashCode();
        }
        return i4 + iHashCode5;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("room_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("anchor_id", 2, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("anchor_open_id", 5000, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("show_users", 3, new C1607280rop(new C21247617yh("webcast.data.RecommendRealTimeChorusShowUser")), new AObjectS15S0000000_5(251));
        C21247917yk c21247917yk5 = new C21247917yk("desc", 4, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C262010A8m.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.KtvSongStruct.RecommendRealTimeChorusInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C262010A8m.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C262010A8m.class, obj.getClass())) {
            return false;
        }
        C262010A8m c262010A8m = (C262010A8m) obj;
        if (!Intrinsics.areEqual(this.b, c262010A8m.b) || !Intrinsics.areEqual(this.c, c262010A8m.c) || !Intrinsics.areEqual(this.d, c262010A8m.d) || !Intrinsics.areEqual(this.e, c262010A8m.e) || !Intrinsics.areEqual(this.f, c262010A8m.f)) {
            return false;
        }
        return true;
    }
}
