package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09it, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2492009it implements InterfaceC2508409lX {
    public static final C21247717yi c;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("text")
    public String b;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2492009it() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = "";
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("text", 1, C260390A2g.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2492009it.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GiftUnselectedBottomInfo");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(C2492009it.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2492009it(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = "";
        reflectiveFlexDataNode.initWith(reader, c);
    }
}
