package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.LiveDSLModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ACh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263000ACh implements InterfaceC2508409lX {
    public static final C21247717yi r;

    @SerializedName("card_id")
    public Integer a;

    @SerializedName("dsl_detail")
    public LiveDSLModel b;

    @SerializedName("init_fields")
    public List<String> c;

    @SerializedName("duration_ms")
    public Long d;

    @SerializedName("width")
    public Integer e;

    @SerializedName("height")
    public Integer f;

    @SerializedName("bottom")
    public Integer g;

    @SerializedName("top")
    public Integer h;

    @SerializedName("left")
    public Integer i;

    @SerializedName("right")
    public Integer j;

    @SerializedName("trigger_config")
    public C2507109lK k;

    @SerializedName("condition_list")
    public List<C2505609l5> l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("pre_defeat_strategy")
    public C2457309dI f1341m;

    @SerializedName("show_defeat_strategy")
    public C2457509dK n;

    @SerializedName("landscape_config")
    public C262980ACf o;

    @SerializedName("accessible_name")
    public String p;
    public final transient ReflectiveFlexDataNode q;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.q;
    }

    public C263000ACh() {
        this.o = new C262980ACf();
        this.p = "";
        this.q = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("card_id", 1, c260330A2a, null);
        C21247917yk c21247917yk2 = new C21247917yk("dsl_detail", 2, new C21247617yh("webcast.data.DSLDetail"), new AObjectS15S0000000_5(273));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("init_fields", 20, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk4 = new C21247917yk("duration_ms", 21, C0A2Z.LIZJ, null);
        C21247917yk c21247917yk5 = new C21247917yk("width", 10, c260330A2a, null);
        C21247917yk c21247917yk6 = new C21247917yk("height", 11, c260330A2a, null);
        C21247917yk c21247917yk7 = new C21247917yk("bottom", 12, c260330A2a, null);
        C21247917yk c21247917yk8 = new C21247917yk("top", 14, c260330A2a, null);
        C21247917yk c21247917yk9 = new C21247917yk("left", 15, c260330A2a, null);
        C21247917yk c21247917yk10 = new C21247917yk("right", 13, c260330A2a, null);
        C21247917yk c21247917yk11 = new C21247917yk("trigger_config", 30, new C21247617yh("webcast.data.CardTriggerConfig"), new AObjectS15S0000000_5(275));
        C21247917yk c21247917yk12 = new C21247917yk("condition_list", 31, new C1607280rop(new C21247617yh("webcast.data.CardCondition")), new AObjectS15S0000000_5(279));
        C21247917yk c21247917yk13 = new C21247917yk("pre_defeat_strategy", 40, new C21247617yh("webcast.data.CardPreDefeatStrategy"), new AObjectS15S0000000_5(282));
        C21247917yk c21247917yk14 = new C21247917yk("show_defeat_strategy", 41, new C21247617yh("webcast.data.CardShowDefeatStrategy"), new AObjectS15S0000000_5(285));
        C21247917yk c21247917yk15 = new C21247917yk("landscape_config", 60, new C21247617yh("webcast.data.LandScapeConfig"), new AObjectS15S0000000_5(288));
        C21247917yk c21247917yk16 = new C21247917yk("accessible_name", 50, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk16, c21247917yk7, c21247917yk10, c21247917yk, c21247917yk13, c21247917yk4, c21247917yk12, c21247917yk11, c21247917yk2, c21247917yk8, c21247917yk9, c21247917yk14, c21247917yk15, c21247917yk5, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C263000ACh.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CommonCardDisplayInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 16);
        r = new C21247717yi(C263000ACh.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C263000ACh(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.o = new C262980ACf();
        this.p = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.q = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, r);
        if (this.c == null) {
            this.c = new ArrayList();
        }
        if (this.l == null) {
            this.l = new ArrayList();
        }
    }
}
