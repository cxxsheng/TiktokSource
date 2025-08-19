package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09tC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2555909tC implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("view_right")
    public int a;

    @SerializedName("duration")
    public long b;

    @SerializedName("delivery")
    public int c;

    @SerializedName("need_delivery_notice")
    public boolean d;
    public final transient ReflectiveFlexDataNode e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2555909tC(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public C2555909tC() {
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("duration", 3, C0A2Z.LIZJ, null), new C21247917yk("delivery", 6, c260330A2a, null), new C21247917yk("need_delivery_notice", 7, C260360A2d.LIZJ, null), new C21247917yk("view_right", 1, c260330A2a, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2555909tC.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PaidLiveConfig.UserRight");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C2555909tC.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
