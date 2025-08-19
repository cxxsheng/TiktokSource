package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A1Y, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A1Y implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("ticket_panel_six_jump_url")
    public String b;

    @SerializedName("paid_conversion_jump_url")
    public String c;

    @SerializedName("prepay_cashier_jump_url")
    public String d;

    @SerializedName("is_replay")
    public boolean e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0A1Y(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C0A1Y() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("ticket_panel_six_jump_url", 1, c260390A2g, null), new C21247917yk("paid_conversion_jump_url", 3, c260390A2g, null), new C21247917yk("is_replay", 2, C260360A2d.LIZJ, null), new C21247917yk("prepay_cashier_jump_url", 4, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0A1Y.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CameraPaidInfo.PaidLiveBizExtra");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C0A1Y.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
