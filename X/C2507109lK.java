package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09lK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2507109lK implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("strategy")
    public int a;

    @SerializedName("commonTriggerList")
    public List<C2505809l7> b;

    @SerializedName("customTriggerMap")
    public Map<String, String> c;
    public final transient ReflectiveFlexDataNode d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2507109lK(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public C2507109lK() {
        this.d = new ReflectiveFlexDataNode(this);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardTriggerConfig(strategy=");
        sb.append(this.a);
        sb.append(", commonTriggerList=");
        sb.append(this.b);
        sb.append(", customTriggerMap=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("strategy", 1, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("commonTriggerList", 2, new C1607280rop(new C21247617yh("webcast.data.CardTrigger")), new AObjectS15S0000000_5(284));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, new C21247917yk("customTriggerMap", 3, new C1607300ror(c260390A2g, c260390A2g), null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2507109lK.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CardTriggerConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C2507109lK.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
