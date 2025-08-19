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

@ProtoMessage("webcast.api.stamp.GroupProperty.Selector")
/* renamed from: X.0A4y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261090A4y implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("category_key_list")
    public List<String> a;

    @SerializedName("default_key")
    public String b;
    public transient String c;
    public final transient ReflectiveFlexDataNode d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public C261090A4y() {
        this(new ArrayList(), "");
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("category_key_list", 1, new C1607280rop(c260390A2g), null), new C21247917yk("default_key", 2, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C261090A4y.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.GroupProperty.Selector");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        e = new C21247717yi(C261090A4y.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C261090A4y(ProtoReader reader) {
        this(new ArrayList(), "");
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.c = this.b;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
        if (this.a == null) {
            this.a = new ArrayList();
        }
    }

    public C261090A4y(List<String> list, String str) {
        this.a = list;
        this.b = str;
        this.c = str;
        this.d = new ReflectiveFlexDataNode(this);
    }
}
