package X;

import Y.AObjectS332S0100000_43;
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

@ProtoMessage("webcast.open.api.DisableUserMicrophoneResponse.Data")
/* renamed from: X.09ZX, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09ZX implements InterfaceC2508409lX {
    public static final C21247717yi c;

    @SerializedName("disable_state")
    public Map<String, Integer> a;
    public final transient ReflectiveFlexDataNode b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C09ZX(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, c);
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public C09ZX() {
        this.b = new ReflectiveFlexDataNode(this);
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("disable_state", 1, new C1607300ror(C260390A2g.LIZJ, C260330A2a.LIZJ), null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C09ZX.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.DisableUserMicrophoneResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(C09ZX.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
