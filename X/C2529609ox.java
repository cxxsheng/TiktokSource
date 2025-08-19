package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09ox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2529609ox implements InterfaceC2508409lX {
    public static final C21247717yi d;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("main_urls")
    public List<String> b;

    @SerializedName("push_url")
    public String c;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2529609ox() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = new ArrayList();
        this.c = "";
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("main_urls", 1, new C1607280rop(c260390A2g), null), new C21247917yk("push_url", 2, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2529609ox.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChorusCDNInfo.PushInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(C2529609ox.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2529609ox(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = new ArrayList();
        this.c = "";
        reflectiveFlexDataNode.initWith(reader, d);
    }
}
