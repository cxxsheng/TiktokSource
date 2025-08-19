package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.HotVideoCard")
/* renamed from: X.09ZF, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09ZF implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String a;

    @SerializedName("cover_url")
    public String b;

    @SerializedName("schema")
    public String c;

    @SerializedName("card_id")
    public String d;

    @SerializedName("sub_title")
    public String e;
    public final transient ReflectiveFlexDataNode f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C09ZF(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public C09ZF() {
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("cover_url", 2, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("schema", 3, c260390A2g, null), c21247917yk2, new C21247917yk("sub_title", 5, c260390A2g, null), c21247917yk, new C21247917yk("card_id", 4, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C09ZF.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.HotVideoCard");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C09ZF.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
