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

@ProtoMessage("webcast.im.PopBoxContent")
/* renamed from: X.0ACE, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ACE implements InterfaceC2508409lX {
    public static final C21247717yi k;

    @SerializedName("large_type")
    public Integer a;

    @SerializedName("icon_type")
    public Integer b;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String c;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String d;

    @SerializedName("url")
    public String e;

    @SerializedName("count_down_sec")
    public Integer f;

    @SerializedName("button_desc")
    public String g;

    @SerializedName("control_type")
    public String h;
    public String i;
    public final transient ReflectiveFlexDataNode j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0ACE(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.j = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, k);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.j;
    }

    public final String LIZ() {
        String str = this.h;
        if (str == null) {
            return "unknown";
        }
        return str;
    }

    public C0ACE() {
        this.j = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("large_type", 1, c260330A2a, null);
        C21247917yk c21247917yk2 = new C21247917yk("icon_type", 2, c260330A2a, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_TITLE, 4, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_DESC, 5, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("url", 6, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("count_down_sec", 7, c260330A2a, null);
        C21247917yk c21247917yk7 = new C21247917yk("button_desc", 8, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("control_type", 3, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk7, c21247917yk4, c21247917yk3, c21247917yk5, c21247917yk2, c21247917yk6, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0ACE.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PopBoxContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        k = new C21247717yi(C0ACE.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
