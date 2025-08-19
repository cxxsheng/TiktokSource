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

@ProtoMessage("webcast.im.RoomFeatureValue")
/* renamed from: X.0A8j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261980A8j implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("type")
    public String b;

    @SerializedName("value")
    public String c;

    @SerializedName("gen_time")
    public Long d;

    @SerializedName("exp_time")
    public Long e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C261980A8j(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C261980A8j() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("type", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("value", 2, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("gen_time", 3, c0a2z, null), c21247917yk, c21247917yk2, new C21247917yk("exp_time", 4, c0a2z, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C261980A8j.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomFeatureValue");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C261980A8j.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
