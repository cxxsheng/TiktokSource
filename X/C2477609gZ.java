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

@ProtoMessage("webcast.gamecp.api.GamePlayInfo")
/* renamed from: X.09gZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2477609gZ implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("type")
    public int a;

    @SerializedName("platform_receive_condition")
    public int b;

    @SerializedName("platform_receive_param")
    public String c;

    @SerializedName("lottery_receive_condition")
    public int d;

    @SerializedName("id")
    public String e;

    @SerializedName("name")
    public String f;
    public final transient ReflectiveFlexDataNode g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public C2477609gZ() {
        this.a = 1;
        this.b = 2;
        this.c = "";
        this.d = 4;
        this.e = "";
        this.f = "";
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("type", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("platform_receive_condition", 2, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("platform_receive_param", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("lottery_receive_condition", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("id", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("name", 6, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk6, c21247917yk5, c21247917yk, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2477609gZ.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GamePlayInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(C2477609gZ.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2477609gZ(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = 1;
        this.b = 2;
        this.c = "";
        this.d = 4;
        this.e = "";
        this.f = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }
}
