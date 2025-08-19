package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09bR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2445809bR implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("priority")
    public long b;

    @SerializedName("judge_action_higher")
    public Long c;

    @SerializedName("judge_action_same")
    public Long d;

    @SerializedName("judge_action_lower")
    public Long e;

    @SerializedName("judge_action_defeated")
    public Long f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2445809bR() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = -1990L;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("priority", 1, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("judge_action_same", 3, c0a2z, null), new C21247917yk("judge_action_higher", 2, c0a2z, null), new C21247917yk("judge_action_lower", 4, c0a2z, null), new C21247917yk("judge_action_defeated", 5, c0a2z, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2445809bR.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.SameTypePKStrategy");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C2445809bR.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2445809bR(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = -1990L;
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
