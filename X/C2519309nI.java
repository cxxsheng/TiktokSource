package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09nI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2519309nI implements InterfaceC2508409lX {
    public static final C21247717yi l;

    @SerializedName("container_type")
    public int a;

    @SerializedName("container_url")
    public String b;

    @SerializedName("container_template")
    public String c;

    @SerializedName("container_payload")
    public String d;

    @SerializedName("init_fields")
    public List<String> e;

    @SerializedName("width")
    public Integer f;

    @SerializedName("height")
    public Integer g;

    @SerializedName("top")
    public Integer h;

    @SerializedName("right")
    public Integer i;

    @SerializedName("accessible_name")
    public String j;
    public final transient ReflectiveFlexDataNode k;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.k;
    }

    public C2519309nI() {
        this.b = "";
        this.c = "";
        this.d = "";
        this.j = "";
        this.k = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("container_type", 1, c260330A2a, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("container_url", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("container_template", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("container_payload", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("init_fields", 5, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk6 = new C21247917yk("width", 10, c260330A2a, null);
        C21247917yk c21247917yk7 = new C21247917yk("height", 11, c260330A2a, null);
        C21247917yk c21247917yk8 = new C21247917yk("top", 12, c260330A2a, null);
        C21247917yk c21247917yk9 = new C21247917yk("right", 13, c260330A2a, null);
        C21247917yk c21247917yk10 = new C21247917yk("accessible_name", 20, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk5, c21247917yk8, c21247917yk10, c21247917yk, c21247917yk6, c21247917yk9, c21247917yk4, c21247917yk3, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2519309nI.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BizPinAreaDisplayInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        l = new C21247717yi(C2519309nI.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2519309nI(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = "";
        this.c = "";
        this.d = "";
        this.j = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.k = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, l);
        if (this.e == null) {
            this.e = new ArrayList();
        }
    }
}
