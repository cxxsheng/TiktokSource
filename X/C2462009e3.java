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

/* renamed from: X.09e3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2462009e3 implements InterfaceC2508409lX {
    public static final C21247717yi j;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("task_id")
    public long b;

    @SerializedName("type")
    public int c;

    @SerializedName("desc")
    public String d;

    @SerializedName("duration")
    public long e;

    @SerializedName("guest_num")
    public long f;

    @SerializedName("total_score")
    public long g;

    @SerializedName("guest_score")
    public long h;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String i;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2462009e3() {
        this.a = new ReflectiveFlexDataNode(this);
        this.i = "";
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("task_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("type", 2, C260330A2a.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("desc", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("duration", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("guest_num", 5, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("total_score", 6, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, new C21247917yk("guest_score", 7, c0a2z, null), new C21247917yk(MiPushMessage.KEY_EXTRA, 100, c260390A2g, null), c21247917yk, c21247917yk6, c21247917yk5, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2462009e3.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChestTask");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(C2462009e3.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2462009e3(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.i = "";
        reflectiveFlexDataNode.initWith(reader, j);
    }
}
