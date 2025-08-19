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

@ProtoMessage("webcast.gamecp.api.JumpTxInfo")
/* renamed from: X.09rf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2546409rf implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("jump_tx_type")
    public int a;

    @SerializedName("mini_id")
    public String b;

    @SerializedName("mini_path")
    public String c;

    @SerializedName("web_url")
    public String d;

    @SerializedName("mini_type")
    public int e;
    public final transient ReflectiveFlexDataNode f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public C2546409rf() {
        this.b = "";
        this.c = "";
        this.d = "";
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("jump_tx_type", 1, c260330A2a, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("mini_id", 2, c260390A2g, null), new C21247917yk("web_url", 4, c260390A2g, null), new C21247917yk("mini_path", 3, c260390A2g, null), c21247917yk, new C21247917yk("mini_type", 5, c260330A2a, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2546409rf.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.JumpTxInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C2546409rf.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2546409rf(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = "";
        this.c = "";
        this.d = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
