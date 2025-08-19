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

@ProtoMessage("webcast.api.interact.ReportDataResponse.Data")
/* renamed from: X.09lQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2507709lQ implements InterfaceC2508409lX {
    public static final C21247717yi c;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("report_interval")
    public long b;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2507709lQ() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = 5L;
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("report_interval", 1, C0A2Z.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2507709lQ.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interact.ReportDataResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(C2507709lQ.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2507709lQ(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = 5L;
        reflectiveFlexDataNode.initWith(reader, c);
    }
}
