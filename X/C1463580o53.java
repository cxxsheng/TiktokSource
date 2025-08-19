package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.CreateInfoResponse.ConfigInfo")
/* renamed from: X.0o53, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463580o53 implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("pc_live_lynx_schema")
    public String a;

    @SerializedName("support_micro_app_new_slot")
    public boolean b;

    @SerializedName("red_envelope_schema")
    public String c;

    @SerializedName("show_red_envelope")
    public boolean d;

    @SerializedName("customer_service_schema")
    public String e;

    @SerializedName("camera_director_need_polling")
    public boolean f;
    public final transient ReflectiveFlexDataNode g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public C1463580o53() {
        this.a = "";
        this.c = "";
        this.e = "";
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("pc_live_lynx_schema", 2, c260390A2g, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("support_micro_app_new_slot", 1, c260360A2d, null);
        C21247917yk c21247917yk3 = new C21247917yk("red_envelope_schema", 6, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("show_red_envelope", 5, c260360A2d, null);
        C21247917yk c21247917yk5 = new C21247917yk("customer_service_schema", 4, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("camera_director_need_polling", 9, c260360A2d, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk6, c21247917yk4, c21247917yk3, c21247917yk2, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C1463580o53.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.CreateInfoResponse.ConfigInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(C1463580o53.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1463580o53(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.c = "";
        this.e = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }
}
