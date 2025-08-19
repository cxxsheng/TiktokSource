package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.gift.ExhibitionAdvancedTask")
/* renamed from: X.0A4b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260860A4b implements InterfaceC2508409lX {
    public static final C21247717yi h;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("group_id")
    public long b;

    @SerializedName("task_id")
    public String c;

    @SerializedName("threshold")
    public long d;

    @SerializedName("current_count")
    public long e;

    @SerializedName("reward_star_count")
    public long f;

    @SerializedName("is_finished")
    public boolean g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C260860A4b() {
        this(0L, "", 0L, 0L, 0L, false);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("group_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("task_id", 2, C260390A2g.LIZJ, null);
        C21247917yk c21247917yk3 = new C21247917yk("threshold", 3, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("reward_star_count", 5, c0a2z, null), c21247917yk, new C21247917yk("current_count", 4, c0a2z, null), c21247917yk2, c21247917yk3, new C21247917yk("is_finished", 6, C260360A2d.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C260860A4b.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.ExhibitionAdvancedTask");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(C260860A4b.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C260860A4b(ProtoReader reader) {
        this(0L, "", 0L, 0L, 0L, false);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    public C260860A4b(long j, String taskID, long j2, long j3, long j4, boolean z) {
        Intrinsics.checkNotNullParameter(taskID, "taskID");
        this.a = new ReflectiveFlexDataNode(this);
        this.b = j;
        this.c = taskID;
        this.d = j2;
        this.e = j3;
        this.f = j4;
        this.g = z;
    }
}
