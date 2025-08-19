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

@ProtoMessage("webcast.open.api.GetPerformanceTaskStatusResponse.Data")
/* renamed from: X.09eo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2466709eo implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("status")
    public int a;

    @SerializedName("min_run_minute")
    public long b;

    @SerializedName("can_stop")
    public boolean c;
    public final transient ReflectiveFlexDataNode d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2466709eo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public C2466709eo() {
        this.d = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("min_run_minute", 2, C0A2Z.LIZJ, null), new C21247917yk("can_stop", 3, C260360A2d.LIZJ, null), new C21247917yk("status", 1, C260330A2a.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2466709eo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.GetPerformanceTaskStatusResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C2466709eo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
