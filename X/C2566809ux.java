package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09ux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2566809ux implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("stream")
    public String b;

    @SerializedName("play_info")
    public C2567009uz c;

    @SerializedName("push_info")
    public C2529609ox d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2566809ux() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = "";
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("stream", 1, C260390A2g.LIZJ, null), new C21247917yk("push_info", 3, new C21247617yh("webcast.data.ChorusCDNInfo.PushInfo"), new AObjectS15S0000000_5(103)), new C21247917yk("play_info", 2, new C21247617yh("webcast.data.ChorusCDNInfo.PlayInfo"), new AObjectS15S0000000_5(102))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2566809ux.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChorusCDNInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C2566809ux.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2566809ux(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = "";
        reflectiveFlexDataNode.initWith(reader, e);
    }
}
