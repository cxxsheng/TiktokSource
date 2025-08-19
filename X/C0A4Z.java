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

@ProtoMessage("webcast.api.gift.ExhibitionStarInfo")
/* renamed from: X.0A4Z, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A4Z implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("group_id")
    public long b;

    @SerializedName("task_id")
    public String c;

    @SerializedName("threshold")
    public long d;

    @SerializedName("current_count")
    public long e;

    @SerializedName("has_reward")
    public boolean f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C0A4Z() {
        this(0L, "", 0L, 0L, false);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("group_id", 1, c0a2z, null), new C21247917yk("current_count", 4, c0a2z, null), new C21247917yk("task_id", 2, C260390A2g.LIZJ, null), new C21247917yk("threshold", 3, c0a2z, null), new C21247917yk("has_reward", 5, C260360A2d.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0A4Z.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.ExhibitionStarInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C0A4Z.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0A4Z(ProtoReader reader) {
        this(0L, "", 0L, 0L, false);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    public C0A4Z(long j, String taskID, long j2, long j3, boolean z) {
        Intrinsics.checkNotNullParameter(taskID, "taskID");
        this.a = new ReflectiveFlexDataNode(this);
        this.b = j;
        this.c = taskID;
        this.d = j2;
        this.e = j3;
        this.f = z;
    }
}
