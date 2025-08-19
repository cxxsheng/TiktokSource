package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.PaidLiveInfo")
/* renamed from: X.0o4z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463540o4z implements InterfaceC2508409lX {
    public static final C21247717yi k;

    @SerializedName("paid_live_create_right")
    public int a;

    @SerializedName("paid_live_create_rights")
    public List<Integer> b;

    @SerializedName("replay_right")
    public boolean c;

    @SerializedName("has_sign")
    public boolean d;

    @SerializedName("need_recall")
    public boolean e;

    @SerializedName("recall_text")
    public String f;

    @SerializedName("recall_type")
    public int g;

    @SerializedName("skip_ticket_list")
    public boolean h;

    @SerializedName("has_upcoming_ticket")
    public boolean i;
    public final transient ReflectiveFlexDataNode j;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.j;
    }

    public C1463540o4z() {
        this.b = new ArrayList();
        this.f = "";
        this.j = new ReflectiveFlexDataNode(this);
    }

    public final boolean LIZIZ() {
        if ((!this.b.isEmpty()) && !this.b.contains(0)) {
            return true;
        }
        return false;
    }

    public final boolean LIZ() {
        if (!this.b.isEmpty()) {
            if (this.b.contains(1) || this.b.contains(3)) {
                return true;
            }
            return false;
        }
        return false;
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("paid_live_create_right", 1, c260330A2a, null);
        C21247917yk c21247917yk2 = new C21247917yk("paid_live_create_rights", 4, new C1607280rop(c260330A2a), null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("replay_right", 2, c260360A2d, null);
        C21247917yk c21247917yk4 = new C21247917yk("has_sign", 3, c260360A2d, null);
        C21247917yk c21247917yk5 = new C21247917yk("need_recall", 5, c260360A2d, null);
        C21247917yk c21247917yk6 = new C21247917yk("recall_text", 6, C260390A2g.LIZJ, null);
        C21247917yk c21247917yk7 = new C21247917yk("recall_type", 7, C0A2Z.LIZJ, null);
        C21247917yk c21247917yk8 = new C21247917yk("skip_ticket_list", 8, c260360A2d, null);
        C21247917yk c21247917yk9 = new C21247917yk("has_upcoming_ticket", 9, c260360A2d, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk9, c21247917yk, c21247917yk2, c21247917yk4, c21247917yk3, c21247917yk6, c21247917yk8, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C1463540o4z.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.PaidLiveInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        k = new C21247717yi(C1463540o4z.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1463540o4z(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = new ArrayList();
        this.f = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.j = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, k);
    }
}
