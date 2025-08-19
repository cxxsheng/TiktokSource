package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09iL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2488609iL implements InterfaceC2508409lX {
    public static final C21247717yi k;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("panel_schema")
    public String b;

    @SerializedName("period_texts")
    public List<C09Z3> c;

    @SerializedName("display_duration")
    public int d;

    @SerializedName("jump_schema")
    public String e;

    @SerializedName("animation_type")
    public String f;

    @SerializedName("animation_gap")
    public int g;

    @SerializedName("animation_freq")
    public int h;

    @SerializedName("text_round_period")
    public int i;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String j;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2488609iL() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = "";
        this.c = CollectionsKt__CollectionsKt.emptyList();
        this.e = "";
        this.f = "";
        this.g = 1;
        this.h = 1;
        this.i = 1;
        this.j = "";
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("panel_schema", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("period_texts", 2, new C1607280rop(new C21247617yh("webcast.data.GiftPanelTopperTray.PeriodText")), new AObjectS15S0000000_5(997));
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("display_duration", 3, c260330A2a, null);
        C21247917yk c21247917yk4 = new C21247917yk("jump_schema", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("animation_type", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("animation_gap", 6, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("text_round_period", 8, c260330A2a, null), c21247917yk2, c21247917yk, c21247917yk3, new C21247917yk(MiPushMessage.KEY_EXTRA, 9, c260390A2g, null), c21247917yk4, c21247917yk5, new C21247917yk("animation_freq", 7, c260330A2a, null), c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2488609iL.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GiftPanelTopperTray");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        k = new C21247717yi(C2488609iL.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2488609iL(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = "";
        this.c = CollectionsKt__CollectionsKt.emptyList();
        this.e = "";
        this.f = "";
        this.g = 1;
        this.h = 1;
        this.i = 1;
        this.j = "";
        reflectiveFlexDataNode.initWith(reader, k);
    }
}
