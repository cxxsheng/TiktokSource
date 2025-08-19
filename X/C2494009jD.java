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

@ProtoMessage("webcast.gamecp.api.PromotionData")
/* renamed from: X.09jD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2494009jD implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("reserve_total_num")
    public String a;

    @SerializedName("reserve_today_num")
    public String b;

    @SerializedName("sum_income")
    public String c;

    @SerializedName("today_charge")
    public String d;

    @SerializedName("today_income")
    public String e;
    public final transient ReflectiveFlexDataNode f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public C2494009jD() {
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("reserve_total_num", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("reserve_today_num", 2, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("sum_income", 3, c260390A2g, null), new C21247917yk("today_income", 5, c260390A2g, null), c21247917yk2, c21247917yk, new C21247917yk("today_charge", 4, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2494009jD.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.PromotionData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C2494009jD.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2494009jD(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
