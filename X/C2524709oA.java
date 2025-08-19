package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.user.VisibleStatusFullUpdateData")
/* renamed from: X.09oA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2524709oA implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("update_failed_uid_list")
    public List<Long> a;

    @SerializedName("cancel_failed_uid_list")
    public List<Long> b;

    @SerializedName("status_code")
    public Integer c;

    @SerializedName("err_msg")
    public String d;
    public final transient ReflectiveFlexDataNode e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2524709oA(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
        if (this.a == null) {
            this.a = new ArrayList();
        }
        if (this.b == null) {
            this.b = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public C2524709oA() {
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("status_code", 3, C260330A2a.LIZJ, null), new C21247917yk("update_failed_uid_list", 1, new C1607280rop(c0a2z), null), new C21247917yk("err_msg", 4, C260390A2g.LIZJ, null), new C21247917yk("cancel_failed_uid_list", 2, new C1607280rop(c0a2z), null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2524709oA.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.VisibleStatusFullUpdateData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C2524709oA.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
