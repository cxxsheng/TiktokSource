package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.ContentOpenTreasureDetail")
/* renamed from: X.09Ur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2423009Ur implements InterfaceC2508409lX {
    public static final C21247717yi i;

    @SerializedName("coin_task_type")
    public int a;

    @SerializedName("content_new")
    public String b;

    @SerializedName("content_receive")
    public String c;

    @SerializedName("count_down_key")
    public String d;

    @SerializedName("count_down")
    public long e;

    @SerializedName("content_new_seconds")
    public int f;

    @SerializedName("content_receive_roll")
    public List<String> g;
    public final transient ReflectiveFlexDataNode h;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.h;
    }

    public C2423009Ur() {
        this.b = "";
        this.c = "";
        this.d = "";
        this.h = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("coin_task_type", 1, c260330A2a, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("content_new", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("content_receive", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("count_down_key", 4, c260390A2g, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, new C21247917yk("content_new_seconds", 6, c260330A2a, null), c21247917yk, new C21247917yk("count_down", 5, C0A2Z.LIZJ, null), c21247917yk2, c21247917yk4, new C21247917yk("content_receive_roll", 7, new C1607280rop(c260390A2g), null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2423009Ur.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ContentOpenTreasureDetail");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(C2423009Ur.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2423009Ur(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = "";
        this.c = "";
        this.d = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.h = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
        if (this.g == null) {
            this.g = new ArrayList();
        }
    }
}
