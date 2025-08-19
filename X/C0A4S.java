package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A4S, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A4S extends Extra implements InterfaceC2508409lX {
    public static final C21247717yi j;

    @SerializedName("coupon")
    public String a;

    @SerializedName("coupon_description")
    public String b;

    @SerializedName("coupon_detail")
    public List<C0A46> c;

    @SerializedName("rebate_amount")
    public long d;

    @SerializedName("deduct_amount")
    public long e;

    @SerializedName("rebate_message")
    public String f;

    @SerializedName("status")
    public int g;

    @SerializedName("success_toast")
    public String h;
    public final transient ReflectiveFlexDataNode i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0A4S(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.i = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.i;
    }

    public C0A4S() {
        this.i = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("coupon", 2, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("coupon_description", 3, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("coupon_detail", 4, new C1607280rop(new C21247617yh("webcast.api.wallet.QueryOrderResult.CouponDetailData")), new AObjectS15S0000000_5(100));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("rebate_amount", 5, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, new C21247917yk("deduct_amount", 7, c0a2z, null), new C21247917yk("success_toast", 10, c260390A2g, null), c21247917yk, c21247917yk4, c21247917yk3, new C21247917yk("rebate_message", 6, c260390A2g, null), new C21247917yk("status", 8, c0a2z, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0A4S.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.wallet.QueryOrderResult.ChargeOrderExtra");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(C0A4S.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
