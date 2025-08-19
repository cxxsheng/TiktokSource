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

/* renamed from: X.09dn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2460409dn implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("card_color")
    public String b;

    @SerializedName("card_url")
    public String c;

    @SerializedName("card_bg_url")
    public String d;

    @SerializedName("card_mini_url")
    public String e;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2460409dn() {
        this.a = new ReflectiveFlexDataNode(this);
        this.f = "";
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("card_color", 1, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("card_bg_url", 3, c260390A2g, null), new C21247917yk("card_mini_url", 4, c260390A2g, null), new C21247917yk("card_url", 2, c260390A2g, null), new C21247917yk(MiPushMessage.KEY_EXTRA, 100, c260390A2g, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2460409dn.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChestCardResource");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C2460409dn.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2460409dn(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.f = "";
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
