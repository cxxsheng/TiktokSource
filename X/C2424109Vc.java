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

@ProtoMessage("webcast.data.TouchPositionMeta")
/* renamed from: X.09Vc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2424109Vc implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("id")
    public long a;

    @SerializedName("meta_id")
    public long b;

    @SerializedName("template")
    public long c;

    @SerializedName("duration")
    public long d;

    @SerializedName("priority")
    public long e;

    @SerializedName("position")
    public int f;
    public final transient ReflectiveFlexDataNode g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2424109Vc(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public C2424109Vc() {
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("meta_id", 2, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("template", 4, c0a2z, null), new C21247917yk("duration", 6, c0a2z, null), c21247917yk2, c21247917yk, new C21247917yk("position", 3, C260330A2a.LIZJ, null), new C21247917yk("priority", 8, c0a2z, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2424109Vc.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TouchPositionMeta");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(C2424109Vc.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
