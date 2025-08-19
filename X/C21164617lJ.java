package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.recharge.model.diamond.IDiamondExtra;
import com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond;
import com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.IChargeDeal;
import com.bytedance.android.livesdkapi.depend.model.IOneKeyPay;
import com.bytedance.android.livesdkapi.depend.model.IPrePayCashierInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17lJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21164617lJ extends Extra implements InterfaceC2508409lX {
    public static final C21247717yi u;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("default_packet_id")
    public long b;

    @SerializedName("first_charge_packet_id")
    public long c;

    @SerializedName("recently_purchased_packet_id")
    public int d;

    @SerializedName("allow_diamond_exchange")
    public boolean e;

    @SerializedName("customized_diamonds")
    public List<? extends ICustomDiamond> f;

    @SerializedName("recommend_customed_price")
    public List<Long> g;

    @SerializedName("default_diamond_id")
    public long h;

    @SerializedName("cashier_info")
    public IPrePayCashierInfo i;

    @SerializedName("banner_lynx_url")
    public String j;

    @SerializedName("need_manually_accept_agreement")
    public int k;

    @SerializedName("diamond_extra_for_create_order")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("top_panel_diamond")
    public IChargeDeal f4444m;

    @SerializedName("allowed_combination_pay")
    public boolean n;

    @SerializedName("one_key_pay")
    public IOneKeyPay o;

    @SerializedName("describe_recommended_diamond_id")
    public long p;

    @SerializedName("is_first_charge")
    public boolean q;

    @SerializedName("diamond_extra_info")
    public Map<Long, ? extends IDiamondExtra> r;

    @SerializedName("cache_strategy")
    public long s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("panel_extra_info_map")
    public Map<Long, ? extends IPanelExtraInfo> f4445t;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C21164617lJ() {
        this.a = new ReflectiveFlexDataNode(this);
        this.f = CollectionsKt__CollectionsKt.emptyList();
        this.g = CollectionsKt__CollectionsKt.emptyList();
        this.r = MapsKt__MapsKt.emptyMap();
        this.f4445t = MapsKt__MapsKt.emptyMap();
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("default_packet_id", 2, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("first_charge_packet_id", 3, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("recently_purchased_packet_id", 11, c0a2z, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("allow_diamond_exchange", 10, c260360A2d, null);
        C21247917yk c21247917yk5 = new C21247917yk("customized_diamonds", 12, new C1607280rop(new C21247617yh("webcast.data.CustomizedDiamond")), new AObjectS46S0000000_43(128));
        C21247917yk c21247917yk6 = new C21247917yk("recommend_customed_price", 14, new C1607280rop(c0a2z), null);
        C21247917yk c21247917yk7 = new C21247917yk("default_diamond_id", 15, c0a2z, null);
        C21247917yk c21247917yk8 = new C21247917yk("cashier_info", 24, new C21247617yh("webcast.api.diamond.PrePayCashierInfo"), new AObjectS46S0000000_43(129));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk9 = new C21247917yk("banner_lynx_url", 18, c260390A2g, null);
        C21247917yk c21247917yk10 = new C21247917yk("need_manually_accept_agreement", 27, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk11 = new C21247917yk("diamond_extra_for_create_order", 31, c260390A2g, null);
        C21247917yk c21247917yk12 = new C21247917yk("top_panel_diamond", 16, new C21247617yh("webcast.data.Diamond"), new AObjectS46S0000000_43(130));
        C21247917yk c21247917yk13 = new C21247917yk("allowed_combination_pay", 19, c260360A2d, null);
        C21247917yk c21247917yk14 = new C21247917yk("one_key_pay", 17, new C21247617yh("webcast.api.diamond.OneKeyPay"), new AObjectS46S0000000_43(131));
        C21247917yk c21247917yk15 = new C21247917yk("describe_recommended_diamond_id", 20, c0a2z, null);
        C21247917yk c21247917yk16 = new C21247917yk("is_first_charge", 23, c260360A2d, null);
        C21247917yk c21247917yk17 = new C21247917yk("diamond_extra_info", 25, new C1607300ror(c0a2z, new C21247617yh("webcast.api.diamond.DiamondExtra")), new AObjectS46S0000000_43(132));
        C21247917yk c21247917yk18 = new C21247917yk("cache_strategy", 26, c0a2z, null);
        C21247917yk c21247917yk19 = new C21247917yk("panel_extra_info_map", 29, new C1607300ror(c0a2z, new C21247617yh("webcast.data.DiamondBuyPanelExtraInfo")), new AObjectS46S0000000_43(133));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk8, c21247917yk7, c21247917yk18, c21247917yk3, c21247917yk17, c21247917yk, c21247917yk16, c21247917yk19, c21247917yk9, c21247917yk12, c21247917yk11, c21247917yk6, c21247917yk2, c21247917yk13, c21247917yk4, c21247917yk10, c21247917yk14, c21247917yk15};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C21164617lJ.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.diamond.ListResult.ListResultExtra");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 19);
        u = new C21247717yi(C21164617lJ.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C21164617lJ(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.f = CollectionsKt__CollectionsKt.emptyList();
        this.g = CollectionsKt__CollectionsKt.emptyList();
        this.r = MapsKt__MapsKt.emptyMap();
        this.f4445t = MapsKt__MapsKt.emptyMap();
        reflectiveFlexDataNode.initWith(reader, u);
    }
}
