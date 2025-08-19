package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09Wf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2427009Wf implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("rtc_room_id")
    public String b;

    @SerializedName("rtc_user_id")
    public String c;

    @SerializedName("rtc_app_id")
    public String d;

    @SerializedName("mix_stream_task_id")
    public String e;

    @SerializedName("public_stream_id")
    public String f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2427009Wf(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2427009Wf() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("rtc_room_id", 1, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("rtc_user_id", 2, c260390A2g, null), new C21247917yk("public_stream_id", 5, c260390A2g, null), c21247917yk, new C21247917yk("rtc_app_id", 3, c260390A2g, null), new C21247917yk("mix_stream_task_id", 4, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2427009Wf.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.OrderSingGenStreamInfoResponse.OrderSingStreamInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C2427009Wf.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
