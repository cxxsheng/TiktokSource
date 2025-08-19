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

@ProtoMessage("webcast.data.RoomFeedData.DrawerConfig.FreqInfo")
/* renamed from: X.0A7W, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A7W implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("show_duration")
    public int b;

    @SerializedName("freq_key")
    public String c;

    @SerializedName("freq_duration")
    public int d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0A7W(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C0A7W() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("show_duration", 1, c260330A2a, null);
        C21247917yk c21247917yk2 = new C21247917yk("freq_key", 2, C260390A2g.LIZJ, null);
        C21247917yk c21247917yk3 = new C21247917yk("freq_duration", 3, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0A7W.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomFeedData.DrawerConfig.FreqInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C0A7W.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
