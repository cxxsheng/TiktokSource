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

@ProtoMessage("webcast.im.SportsQuizOption")
/* renamed from: X.09cX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2452609cX implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("option_id")
    public long a;

    @SerializedName("option_desc")
    public String b;

    @SerializedName("bet_amount")
    public long c;

    @SerializedName("bet_amount_str")
    public String d;

    @SerializedName("rate")
    public double e;

    @SerializedName("rate_str")
    public String f;
    public final transient ReflectiveFlexDataNode g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2452609cX(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public C2452609cX() {
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("option_id", 1, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("option_desc", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("bet_amount", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("bet_amount_str", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("rate", 5, C260370A2e.LIZJ, null);
        C21247917yk c21247917yk6 = new C21247917yk("rate_str", 6, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk4, c21247917yk5, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2452609cX.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SportsQuizOption");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(C2452609cX.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
