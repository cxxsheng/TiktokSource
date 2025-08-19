package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09cU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2452309cU implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("privilege_panel_schema")
    public String a;

    @SerializedName("privilege_card_schema")
    public String b;
    public final transient ReflectiveFlexDataNode c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2452309cU(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public C2452309cU() {
        this.c = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("privilege_card_schema", 2, c260390A2g, null), new C21247917yk("privilege_panel_schema", 1, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2452309cU.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PrivilegeUrl");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(C2452309cU.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
