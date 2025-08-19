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

@ProtoMessage("webcast.im.ExperiencePreviewInfoActionMessage")
/* renamed from: X.09iB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2487609iB implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("push_id")
    public String b;

    @SerializedName("anchor_id")
    public String c;

    @SerializedName("action")
    public Integer d;

    @SerializedName("anchor_open_id")
    public String e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2487609iB(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2487609iB() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("anchor_id", 2, c260390A2g, null), new C21247917yk("push_id", 1, c260390A2g, null), new C21247917yk("action", 3, C260330A2a.LIZJ, null), new C21247917yk("anchor_open_id", 5000, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2487609iB.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ExperiencePreviewInfoActionMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C2487609iB.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
