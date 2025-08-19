package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.LightInteractionAction")
/* renamed from: X.09jJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2494609jJ implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("action_type")
    public long b;

    @SerializedName("toast")
    public String c;

    @SerializedName("request_params")
    public Map<String, String> d;

    @SerializedName("click_mob")
    public C2454409cp e;

    @SerializedName("after_click_piece")
    public TextPiece f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2494609jJ(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2494609jJ() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("action_type", 1, C0A2Z.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("toast", 2, c260390A2g, null), c21247917yk, new C21247917yk("after_click_piece", 5, new C21247617yh("webcast.data.TextPiece"), new AObjectS15S0000000_5(467)), new C21247917yk("request_params", 3, new C1607300ror(c260390A2g, c260390A2g), null), new C21247917yk("click_mob", 4, new C21247617yh("webcast.data.ClickMob"), new AObjectS15S0000000_5(466))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2494609jJ.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LightInteractionAction");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C2494609jJ.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
