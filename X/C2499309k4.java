package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.VisibleCheckResponse.Data")
/* renamed from: X.09k4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2499309k4 implements InterfaceC2508409lX {
    public static final C21247717yi d;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("check_result")
    public Map<String, Integer> b;

    @SerializedName("result_msg")
    public Map<String, String> c;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2499309k4() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = new HashMap();
        this.c = new HashMap();
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("check_result", 1, new C1607300ror(c260390A2g, C260330A2a.LIZJ), null);
        C21247917yk c21247917yk2 = new C21247917yk("result_msg", 2, new C1607300ror(c260390A2g, c260390A2g), null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2499309k4.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.VisibleCheckResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(C2499309k4.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2499309k4(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = new HashMap();
        this.c = new HashMap();
        reflectiveFlexDataNode.initWith(reader, d);
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
    }
}
