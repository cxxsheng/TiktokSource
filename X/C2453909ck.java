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

@ProtoMessage("webcast.streamstatus.monitor.MonitorEventReportResponse")
/* renamed from: X.09ck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2453909ck implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("ret_msg")
    public String a;

    @SerializedName("task_id")
    public String b;

    @SerializedName("ret_code")
    public int c;
    public final transient ReflectiveFlexDataNode d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public C2453909ck() {
        this.a = "";
        this.b = "";
        this.d = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("task_id", 3, c260390A2g, null), new C21247917yk("ret_msg", 1, c260390A2g, null), new C21247917yk("ret_code", 2, C0A2Z.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2453909ck.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.streamstatus.monitor.MonitorEventReportResponse");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C2453909ck.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2453909ck(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }
}
