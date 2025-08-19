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

/* renamed from: X.09nQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2520109nQ implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("mention_user_ids")
    public List<String> b;

    @SerializedName("mention_webcast_user_ids")
    public List<String> c;

    @SerializedName("show_time")
    public long d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2520109nQ(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2520109nQ() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("mention_webcast_user_ids", 2, new C1607280rop(c260390A2g), null), new C21247917yk("show_time", 3, C0A2Z.LIZJ, null), new C21247917yk("mention_user_ids", 1, new C1607280rop(c260390A2g), null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2520109nQ.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChatMentionInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C2520109nQ.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
