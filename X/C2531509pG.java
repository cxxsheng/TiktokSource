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

/* renamed from: X.09pG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2531509pG implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("theme_id")
    public long b;

    @SerializedName("theme_name")
    public String c;

    @SerializedName("role_list")
    public List<C2531709pI> d;

    @SerializedName("audit_reason")
    public String e;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2531509pG() {
        this.a = new ReflectiveFlexDataNode(this);
        this.c = "";
        this.d = CollectionsKt__CollectionsKt.emptyList();
        this.e = "";
        this.f = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("theme_id", 1, C0A2Z.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("theme_name", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("role_list", 3, new C1607280rop(new C21247617yh("webcast.data.InteractActingRoleInfo")), new AObjectS15S0000000_5(258));
        C21247917yk c21247917yk4 = new C21247917yk("audit_reason", 5, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_EXTRA, 100, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2531509pG.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.InteractActingThemeRole");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C2531509pG.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2531509pG(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.c = "";
        this.d = CollectionsKt__CollectionsKt.emptyList();
        this.e = "";
        this.f = "";
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
