package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A7t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261820A7t implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("gift_effect_id")
    public int b;

    @SerializedName("display_gap")
    public int c;

    @SerializedName("display_freq")
    public int d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C261820A7t() {
        this.a = new ReflectiveFlexDataNode(this);
        this.c = 1;
        this.d = 1;
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("gift_effect_id", 1, c260330A2a, null);
        C21247917yk c21247917yk2 = new C21247917yk("display_gap", 2, c260330A2a, null);
        C21247917yk c21247917yk3 = new C21247917yk("display_freq", 3, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C261820A7t.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EnterGiftAnimation");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C261820A7t.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C261820A7t(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.c = 1;
        this.d = 1;
        reflectiveFlexDataNode.initWith(reader, e);
    }
}
