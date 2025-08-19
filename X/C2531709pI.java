package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09pI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2531709pI implements InterfaceC2508409lX {
    public static final C21247717yi h;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("role_id")
    public long b;

    @SerializedName("avatar_thumb")
    public IImageModel c;

    @SerializedName("nick_name")
    public String d;

    @SerializedName("pos")
    public int e;

    @SerializedName("audit_status")
    public int f;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2531709pI() {
        this.a = new ReflectiveFlexDataNode(this);
        this.d = "";
        this.g = "";
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("role_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("avatar_thumb", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(249));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("nick_name", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("pos", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("audit_status", 5, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk6 = new C21247917yk(MiPushMessage.KEY_EXTRA, 100, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk3, c21247917yk6, c21247917yk2, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2531709pI.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.InteractActingRoleInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(C2531709pI.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2531709pI(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.d = "";
        this.g = "";
        reflectiveFlexDataNode.initWith(reader, h);
    }
}
