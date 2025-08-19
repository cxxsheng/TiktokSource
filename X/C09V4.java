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

@ProtoMessage("webcast.data.ShelfCardTradeElement")
/* renamed from: X.09V4, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09V4 implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("card_data_title")
    public String b;

    @SerializedName("card_data_value")
    public String c;

    @SerializedName("type")
    public String d;

    @SerializedName("live_card_show_index")
    public int e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C09V4(ProtoReader reader) {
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

    public C09V4() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("card_data_title", 1, c260390A2g, null), new C21247917yk("card_data_value", 2, c260390A2g, null), new C21247917yk("live_card_show_index", 4, C260330A2a.LIZJ, null), new C21247917yk("type", 3, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C09V4.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShelfCardTradeElement");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C09V4.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
