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

@ProtoMessage("webcast.gamecp.api.UserClaimCoupon")
/* renamed from: X.09rG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2543909rG implements InterfaceC2508409lX {
    public static final C21247717yi j;

    @SerializedName("coupon_id")
    public String a;

    @SerializedName("coupon_discount_amount")
    public Long b;

    @SerializedName("coupon_discount_limit")
    public Long c;

    @SerializedName("coupon_expire_time")
    public Long d;

    @SerializedName("is_default")
    public Boolean e;

    @SerializedName("coupon_template_id")
    public String f;

    @SerializedName("coupon_type")
    public Long g;

    @SerializedName("coupon_name")
    public String h;
    public final transient ReflectiveFlexDataNode i;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.i;
    }

    public C2543909rG() {
        this.a = "";
        this.b = 0L;
        this.c = 0L;
        this.d = 0L;
        this.e = Boolean.FALSE;
        this.f = "";
        this.g = 0L;
        this.h = "";
        this.i = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("coupon_id", 1, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("coupon_discount_amount", 2, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("coupon_discount_limit", 3, c0a2z, null), c21247917yk, c21247917yk2, new C21247917yk("coupon_expire_time", 4, c0a2z, null), new C21247917yk("is_default", 5, C260360A2d.LIZJ, null), new C21247917yk("coupon_type", 7, c0a2z, null), new C21247917yk("coupon_name", 8, c260390A2g, null), new C21247917yk("coupon_template_id", 6, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2543909rG.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.UserClaimCoupon");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(C2543909rG.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2543909rG(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = 0L;
        this.c = 0L;
        this.d = 0L;
        this.e = Boolean.FALSE;
        this.f = "";
        this.g = 0L;
        this.h = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.i = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
    }
}
