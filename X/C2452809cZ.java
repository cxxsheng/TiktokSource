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

@ProtoMessage("webcast.im.SandwichBorder")
/* renamed from: X.09cZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2452809cZ implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("top")
    public double b;

    @SerializedName("bottom")
    public double c;

    @SerializedName("left")
    public double d;

    @SerializedName("right")
    public double e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2452809cZ(ProtoReader reader) {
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

    public C2452809cZ() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C260370A2e c260370A2e = C260370A2e.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("top", 1, c260370A2e, null), new C21247917yk("left", 3, c260370A2e, null), new C21247917yk("bottom", 2, c260370A2e, null), new C21247917yk("right", 4, c260370A2e, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2452809cZ.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SandwichBorder");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C2452809cZ.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
