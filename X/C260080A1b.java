package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A1b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260080A1b implements InterfaceC2508409lX {

    /* renamed from: t, reason: collision with root package name */
    public static final C21247717yi f1338t;

    @SerializedName("product_id")
    public String a;

    @SerializedName("parent_product_id")
    public String b;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String c;

    @SerializedName("live_status")
    public int d;

    @SerializedName("ticket_status")
    public int e;

    @SerializedName("detail")
    public String f;

    @SerializedName("vid")
    public String g;

    @SerializedName("room_id")
    public String h;

    @SerializedName("delivery_status")
    public int i;

    @SerializedName("live_time")
    public long j;

    @SerializedName("end_time")
    public long k;

    @SerializedName("live_start_time")
    public long l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("live_end_time")
    public long f1339m;

    @SerializedName("view_right")
    public long n;

    @SerializedName("is_replay")
    public boolean o;

    @SerializedName("replay_id")
    public long p;

    @SerializedName("replay_id_str")
    public String q;

    @SerializedName("disable_reason")
    public int r;
    public final transient ReflectiveFlexDataNode s;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C260080A1b(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.s = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f1338t);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.s;
    }

    public C260080A1b() {
        this.s = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("product_id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("parent_product_id", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("live_status", 4, c260330A2a, null);
        C21247917yk c21247917yk5 = new C21247917yk("ticket_status", 5, c260330A2a, null);
        C21247917yk c21247917yk6 = new C21247917yk("detail", 6, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("vid", 7, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("room_id", 8, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk("delivery_status", 9, c260330A2a, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk10 = new C21247917yk("live_time", 10, c0a2z, null);
        C21247917yk c21247917yk11 = new C21247917yk("end_time", 11, c0a2z, null);
        C21247917yk c21247917yk12 = new C21247917yk("live_start_time", 12, c0a2z, null);
        C21247917yk c21247917yk13 = new C21247917yk("live_end_time", 13, c0a2z, null);
        C21247917yk c21247917yk14 = new C21247917yk("view_right", 14, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk8, c21247917yk12, c21247917yk13, c21247917yk10, new C21247917yk("replay_id_str", 17, c260390A2g, null), new C21247917yk("disable_reason", 18, c260330A2a, null), c21247917yk11, new C21247917yk("is_replay", 15, C260360A2d.LIZJ, null), c21247917yk3, c21247917yk7, c21247917yk2, c21247917yk, new C21247917yk("replay_id", 16, c0a2z, null), c21247917yk6, c21247917yk9, c21247917yk14, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C260080A1b.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BindSubProductData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 18);
        f1338t = new C21247717yi(C260080A1b.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
