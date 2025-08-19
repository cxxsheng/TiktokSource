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

@ProtoMessage("webcast.api.anchor.AnchorPermissionStatusResponse.ApplyRule")
/* renamed from: X.0A8c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261910A8c implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public static final int g;
    public static final int h;
    public static final int i;
    public static final int j;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("rule_id")
    public int b;

    @SerializedName("status")
    public int c;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String d;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String e;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C261910A8c() {
        this.a = new ReflectiveFlexDataNode(this);
        this.d = "";
        this.e = "";
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("rule_id", 1, c260330A2a, null);
        C21247917yk c21247917yk2 = new C21247917yk("status", 2, c260330A2a, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk(MiPushMessage.KEY_EXTRA, 4, c260390A2g, null), new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null), c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C261910A8c.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.anchor.AnchorPermissionStatusResponse.ApplyRule");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 4);
        f = new C21247717yi(C261910A8c.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        g = 1;
        h = 2;
        i = 2;
        j = 1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C261910A8c(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.d = "";
        this.e = "";
        reflectiveFlexDataNode.initWith(reader, f);
    }
}
