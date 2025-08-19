package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09mP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2513809mP implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("paid_live_type")
    public int a;

    @SerializedName("view_right")
    public int b;

    @SerializedName("delivery")
    public int c;
    public final transient ReflectiveFlexDataNode d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2513809mP(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public final boolean LIZ() {
        if (this.b != 0) {
            return true;
        }
        return false;
    }

    public C2513809mP() {
        this.d = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("paid_live_type", 1, c260330A2a, null);
        C21247917yk c21247917yk2 = new C21247917yk("view_right", 2, c260330A2a, null);
        C21247917yk c21247917yk3 = new C21247917yk("delivery", 3, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2513809mP.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PrivilegeBaseInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C2513809mP.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
