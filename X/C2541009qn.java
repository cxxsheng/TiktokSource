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

@ProtoMessage("webcast.gamecp.api.CouponTemplate")
/* renamed from: X.09qn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2541009qn implements InterfaceC2508409lX {
    public static final C21247717yi n;

    @SerializedName("template_id")
    public String a;

    @SerializedName("template_name")
    public String b;

    @SerializedName("claim_expire_begin_time")
    public String c;

    @SerializedName("claim_expire_end_time")
    public String d;

    @SerializedName("use_expire_date")
    public String e;

    @SerializedName("user_receive_limit")
    public String f;

    @SerializedName("coupon_discount_type")
    public String g;

    @SerializedName("coupon_discount_amount")
    public String h;

    @SerializedName("coupon_discount_limit")
    public String i;

    @SerializedName("coupon_distribute_type")
    public String j;

    @SerializedName("coupon_type")
    public String k;

    @SerializedName("anchor_distribute_amount")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final transient ReflectiveFlexDataNode f1329m;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2541009qn(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f1329m = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, n);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f1329m;
    }

    public C2541009qn() {
        this.f1329m = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("template_id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("template_name", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("claim_expire_begin_time", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("claim_expire_end_time", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("use_expire_date", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("user_receive_limit", 6, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("coupon_discount_type", 7, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("coupon_discount_amount", 8, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, new C21247917yk("coupon_discount_limit", 9, c260390A2g, null), c21247917yk2, c21247917yk5, c21247917yk7, c21247917yk8, new C21247917yk("anchor_distribute_amount", 12, c260390A2g, null), c21247917yk, new C21247917yk("coupon_distribute_type", 10, c260390A2g, null), c21247917yk6, new C21247917yk("coupon_type", 11, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2541009qn.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.CouponTemplate");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        n = new C21247717yi(C2541009qn.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
