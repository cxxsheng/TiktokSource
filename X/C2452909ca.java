package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09ca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2452909ca implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("rate")
    public double b;

    @SerializedName("start_time")
    public long c;

    @SerializedName("end_time")
    public long d;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String e;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2452909ca() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = 1.0d;
        this.e = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("rate", 1, C260370A2e.LIZJ, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("start_time", 2, c0a2z, null), c21247917yk, new C21247917yk(MiPushMessage.KEY_EXTRA, 100, C260390A2g.LIZJ, null), new C21247917yk("end_time", 3, c0a2z, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2452909ca.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChestCardBonusInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C2452909ca.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2452909ca(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = 1.0d;
        this.e = "";
        reflectiveFlexDataNode.initWith(reader, f);
    }
}
