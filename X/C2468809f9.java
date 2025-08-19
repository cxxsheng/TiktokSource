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

@ProtoMessage("webcast.im.Team")
/* renamed from: X.09f9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2468809f9 implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("team_name")
    public String a;

    @SerializedName("country_code")
    public String b;

    @SerializedName("flag")
    public String c;

    @SerializedName("team_id")
    public String d;

    @SerializedName("score")
    public int e;

    @SerializedName("score_addition")
    public int f;
    public final transient ReflectiveFlexDataNode g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2468809f9(ProtoReader reader) {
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

    public C2468809f9() {
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("team_name", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("country_code", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("flag", 4, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("team_id", 5, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("score", 3, c260330A2a, null);
        C21247917yk c21247917yk6 = new C21247917yk("score_addition", 6, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk5, c21247917yk3, c21247917yk6, c21247917yk4, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2468809f9.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.Team");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(C2468809f9.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
