package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09tK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2556709tK implements InterfaceC2508409lX {
    public static final C21247717yi o;

    @SerializedName("spu_id")
    public long a;

    @SerializedName("spu_id_str")
    public String b;

    @SerializedName("sku_id")
    public long c;

    @SerializedName("sku_id_str")
    public String d;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String e;

    @SerializedName("sub_title")
    public String f;

    @SerializedName("tags")
    public List<String> g;

    @SerializedName("cover")
    public IImageModel h;

    @SerializedName("sell_status")
    public int i;

    @SerializedName("status")
    public int j;

    @SerializedName("ios_pay_price_info")
    public List<C2556509tI> k;

    @SerializedName("android_pay_price_info")
    public List<C2556509tI> l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("user_right")
    public C2555909tC f1336m;
    public final transient ReflectiveFlexDataNode n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2556709tK(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.n = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, o);
        if (this.g == null) {
            this.g = new ArrayList();
        }
        if (this.k == null) {
            this.k = new ArrayList();
        }
        if (this.l == null) {
            this.l = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.n;
    }

    public C2556709tK() {
        this.n = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("spu_id", 1, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("spu_id_str", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("sku_id", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("sku_id_str", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_TITLE, 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("sub_title", 6, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("tags", 7, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk8 = new C21247917yk("cover", 8, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(409));
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk9 = new C21247917yk("sell_status", 9, c260330A2a, null);
        C21247917yk c21247917yk10 = new C21247917yk("status", 10, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk6, c21247917yk3, c21247917yk5, c21247917yk9, c21247917yk7, c21247917yk8, new C21247917yk("android_pay_price_info", 12, new C1607280rop(new C21247617yh("webcast.data.PaidLiveConfig.PriceInfo")), new AObjectS15S0000000_5(411)), new C21247917yk("ios_pay_price_info", 11, new C1607280rop(new C21247617yh("webcast.data.PaidLiveConfig.PriceInfo")), new AObjectS15S0000000_5(410)), c21247917yk2, new C21247917yk("user_right", 13, new C21247617yh("webcast.data.PaidLiveConfig.UserRight"), new AObjectS15S0000000_5(412)), c21247917yk, c21247917yk10};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2556709tK.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PaidLiveConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        o = new C21247717yi(C2556709tK.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
