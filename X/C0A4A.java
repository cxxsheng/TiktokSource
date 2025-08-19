package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.user.GroupLiveBanner.UIConfig")
/* renamed from: X.0A4A, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A4A implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("gradient_color")
    public List<String> b;

    @SerializedName("border_color")
    public String c;

    @SerializedName("title_color")
    public String d;

    @SerializedName("text_color")
    public String e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0A4A(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
        if (this.b == null) {
            this.b = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C0A4A() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("gradient_color", 2, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk2 = new C21247917yk("border_color", 4, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("title_color", 5, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("text_color", 6, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0A4A.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.GroupLiveBanner.UIConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C0A4A.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
