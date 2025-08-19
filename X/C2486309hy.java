package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09hy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2486309hy implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("change_type")
    public Integer a;

    @SerializedName("total")
    public Long b;

    @SerializedName("watching_list_user_toast")
    public String c;

    @SerializedName("operator_user_id")
    public Long d;

    @SerializedName("operator_user_open_id")
    public String e;
    public final transient ReflectiveFlexDataNode f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public C2486309hy() {
        this.a = 0;
        this.b = 0L;
        this.d = 0L;
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("change_type", 1, C260330A2a.LIZJ, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("total", 2, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("watching_list_user_toast", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("operator_user_id", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("operator_user_open_id", 5000, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2486309hy.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GiftCommentCommentListContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C2486309hy.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2486309hy(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = 0;
        this.b = 0L;
        this.d = 0L;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
