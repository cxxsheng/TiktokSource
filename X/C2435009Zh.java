package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.AccompanimentMode;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.ChorusAccompanimentInfo")
/* renamed from: X.09Zh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2435009Zh implements InterfaceC2508409lX {
    public static final C21247717yi d;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("accompaniment_type")
    public int b;

    @SerializedName("chorus_accompanist")
    public C2434809Zf c;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2435009Zh() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = AccompanimentMode.UNKNOWN.getValue();
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("accompaniment_type", 1, C260330A2a.LIZJ, null), new C21247917yk("chorus_accompanist", 2, new C21247617yh("webcast.data.ChorusAccompanist"), new AObjectS15S0000000_5(101))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2435009Zh.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChorusAccompanimentInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(C2435009Zh.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2435009Zh(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = AccompanimentMode.UNKNOWN.getValue();
        reflectiveFlexDataNode.initWith(reader, d);
    }
}
