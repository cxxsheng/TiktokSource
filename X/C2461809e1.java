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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09e1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2461809e1 implements InterfaceC2508409lX {
    public static final C21247717yi h;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("chest_id")
    public long b;

    @SerializedName("open_time")
    public long c;

    @SerializedName("task")
    public C2462009e3 d;

    @SerializedName("desc_list")
    public List<String> e;

    @SerializedName("achieve_task_users")
    public List<C09ZD> f;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2461809e1() {
        this.a = new ReflectiveFlexDataNode(this);
        this.g = "";
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("chest_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("open_time", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("task", 4, new C21247617yh("webcast.data.ChestTask"), new AObjectS15S0000000_5(292));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("desc_list", 5, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk5 = new C21247917yk("achieve_task_users", 255, new C1607280rop(new C21247617yh("webcast.im.WaitChestOpenInfo.AchieveTaskUser")), new AObjectS15S0000000_5(294));
        C21247917yk c21247917yk6 = new C21247917yk(MiPushMessage.KEY_EXTRA, 100, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk3, c21247917yk4, c21247917yk6, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2461809e1.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.WaitChestOpenInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(C2461809e1.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2461809e1(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.g = "";
        reflectiveFlexDataNode.initWith(reader, h);
        if (this.e == null) {
            this.e = new ArrayList();
        }
        if (this.f == null) {
            this.f = new ArrayList();
        }
    }
}
