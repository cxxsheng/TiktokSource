package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gameplay.api.InteractionPlayConfigResponse.Data")
/* renamed from: X.09YC, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09YC implements InterfaceC2508409lX {
    public static final C21247717yi c;

    @SerializedName("create_schema_map")
    public Map<String, String> a;
    public final transient ReflectiveFlexDataNode b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C09YC(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, c);
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public C09YC() {
        this.b = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("create_schema_map", 1, new C1607300ror(c260390A2g, c260390A2g), null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C09YC.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gameplay.api.InteractionPlayConfigResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(C09YC.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
