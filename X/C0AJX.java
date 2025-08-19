package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AJX, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AJX implements InterfaceC2508409lX {
    public static final C21247717yi d;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("main")
    public C0AJY b;

    @SerializedName("secondary")
    public C0AJY c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0AJX(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C0AJX() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("secondary", 2, new C21247617yh("webcast.data.KtvAtmosphereVideoFrameColorData.Color"), new AObjectS15S0000000_5(289)), new C21247917yk("main", 1, new C21247617yh("webcast.data.KtvAtmosphereVideoFrameColorData.Color"), new AObjectS15S0000000_5(287))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0AJX.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.KtvAtmosphereVideoFrameColorData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(C0AJX.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
