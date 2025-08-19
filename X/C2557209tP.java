package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09tP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2557209tP implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("amount")
    public String a;

    @SerializedName("currency")
    public String b;

    @SerializedName("pos")
    public long c;

    @SerializedName("pay_type")
    public List<Integer> d;

    @SerializedName("full_price")
    public String e;

    @SerializedName("countdown_timestamp")
    public long f;
    public final transient ReflectiveFlexDataNode g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2557209tP(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
        if (this.d == null) {
            this.d = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public C2557209tP() {
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("amount", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("currency", 2, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("pos", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("pay_type", 4, new C1607280rop(C260330A2a.LIZJ), null);
        C21247917yk c21247917yk5 = new C21247917yk("full_price", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("countdown_timestamp", 6, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2557209tP.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ProductPriceStruct");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(C2557209tP.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
