package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09tE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2556109tE implements InterfaceC2508409lX {
    public static final C21247717yi j;

    @SerializedName("entity_id")
    public long a;

    @SerializedName("item_list")
    public List<C2497709jo> b;

    @SerializedName("paid_live_type")
    public int c;

    @SerializedName("paid_live_info")
    public C2513809mP d;

    @SerializedName("privilege_url")
    public C2452309cU e;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String f;

    @SerializedName("ui_config")
    public C2556309tG g;

    @SerializedName("entity_config")
    public C2556709tK h;
    public final transient ReflectiveFlexDataNode i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2556109tE(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.i = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
        if (this.b == null) {
            this.b = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.i;
    }

    public C2556109tE() {
        this.i = new ReflectiveFlexDataNode(this);
    }

    public final String LIZIZ() {
        String str;
        long j2;
        long j3;
        C2555909tC c2555909tC;
        C2555909tC c2555909tC2;
        C2556709tK c2556709tK;
        C2555909tC c2555909tC3;
        C2556709tK c2556709tK2 = this.h;
        if (c2556709tK2 == null || (c2555909tC2 = c2556709tK2.f1336m) == null || Integer.valueOf(c2555909tC2.a) == null || ((c2556709tK = this.h) != null && (c2555909tC3 = c2556709tK.f1336m) != null && c2555909tC3.a == 0)) {
            str = "try";
        } else {
            str = "regular";
        }
        C2556709tK c2556709tK3 = this.h;
        if (c2556709tK3 != null && (c2555909tC = c2556709tK3.f1336m) != null) {
            j2 = c2555909tC.b;
        } else {
            j2 = -1;
        }
        C2556309tG c2556309tG = this.g;
        if (c2556309tG != null) {
            j3 = c2556309tG.d;
        } else {
            j3 = 0;
        }
        if (j2 >= j3) {
            return "try_end";
        }
        return str;
    }

    public final String LIZ() {
        List<C2497709jo> list = this.b;
        if (list == null) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (ArraysKt___ArraysKt.contains(new Integer[]{1, 2}, Integer.valueOf(((C2497709jo) obj).b))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((C2497709jo) it.next()).a));
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
        if (strJoinToString$default == null) {
            return "";
        }
        return strJoinToString$default;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("entity_id", 1, C0A2Z.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("item_list", 2, new C1607280rop(new C21247617yh("webcast.data.PaidLiveItemInfo")), new AObjectS15S0000000_5(414));
        C21247917yk c21247917yk3 = new C21247917yk("paid_live_type", 3, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk4 = new C21247917yk("paid_live_info", 4, new C21247617yh("webcast.data.PrivilegeBaseInfo"), new AObjectS15S0000000_5(415));
        C21247917yk c21247917yk5 = new C21247917yk("privilege_url", 6, new C21247617yh("webcast.data.PrivilegeUrl"), new AObjectS15S0000000_5(416));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, new C21247917yk(MiPushMessage.KEY_EXTRA, 5, C260390A2g.LIZJ, null), new C21247917yk("entity_config", 8, new C21247617yh("webcast.data.PaidLiveConfig"), new AObjectS15S0000000_5(418)), c21247917yk5, c21247917yk, new C21247917yk("ui_config", 7, new C21247617yh("webcast.data.PaidLiveUIBaseConfig"), new AObjectS15S0000000_5(417)), c21247917yk4, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2556109tE.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PrivilegeInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(C2556109tE.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
