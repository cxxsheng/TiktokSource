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

@ProtoMessage("webcast.data.EvaluationSummary")
/* renamed from: X.09qd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public class C2540009qd implements InterfaceC2508409lX {
    public static final C21247717yi i;

    @SerializedName("avg_grade")
    public double a;

    @SerializedName("total")
    public long b;

    @SerializedName("is_evaluated")
    public boolean c;

    @SerializedName("hidden_evaluation")
    public int d;

    @SerializedName("handle_evaluation")
    public int e;

    @SerializedName("hidden_comment_summary")
    public boolean f;

    @SerializedName("hidden_total")
    public boolean g;
    public final transient ReflectiveFlexDataNode h;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.h;
    }

    public C2540009qd() {
        this.d = 1;
        this.h = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("avg_grade", 1, C260370A2e.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("total", 2, C0A2Z.LIZJ, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("is_evaluated", 3, c260360A2d, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("hidden_evaluation", 4, c260330A2a, null);
        C21247917yk c21247917yk5 = new C21247917yk("handle_evaluation", 5, c260330A2a, null);
        C21247917yk c21247917yk6 = new C21247917yk("hidden_comment_summary", 6, c260360A2d, null);
        C21247917yk c21247917yk7 = new C21247917yk("hidden_total", 7, c260360A2d, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk7, c21247917yk6, c21247917yk5, c21247917yk, c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2540009qd.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EvaluationSummary");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(C2540009qd.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2540009qd(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.d = 1;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.h = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
    }
}
