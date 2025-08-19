package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09l5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2505609l5 implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("type")
    public int a;

    @SerializedName("value")
    public Long b;
    public final transient ReflectiveFlexDataNode c;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public C2505609l5() {
        this.b = 0L;
        this.c = new ReflectiveFlexDataNode(this);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardCondition(type=");
        sb.append(this.a);
        sb.append(", value=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("type", 1, C260330A2a.LIZJ, null), new C21247917yk("value", 2, C0A2Z.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2505609l5.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CardCondition");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(C2505609l5.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2505609l5(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = 0L;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }
}
