package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ACf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262980ACf implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("is_landscape_supported")
    public Boolean a;

    @SerializedName("width")
    public Integer b;

    @SerializedName("height")
    public Integer c;

    @SerializedName("bottom")
    public Integer d;

    @SerializedName("right")
    public Integer e;
    public final transient ReflectiveFlexDataNode f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public C262980ACf() {
        this.a = Boolean.FALSE;
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("is_landscape_supported", 1, C260360A2d.LIZJ, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("width", 2, c260330A2a, null);
        C21247917yk c21247917yk3 = new C21247917yk("height", 3, c260330A2a, null);
        C21247917yk c21247917yk4 = new C21247917yk("bottom", 4, c260330A2a, null);
        C21247917yk c21247917yk5 = new C21247917yk("right", 5, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk, c21247917yk5, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C262980ACf.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LandScapeConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C262980ACf.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C262980ACf(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = Boolean.FALSE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
