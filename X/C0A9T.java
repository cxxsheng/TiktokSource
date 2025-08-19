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

@ProtoMessage("webcast.gamecp.api.GameCPUserInfo")
/* renamed from: X.0A9T, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A9T implements InterfaceC2508409lX {
    public static final C21247717yi k;

    @SerializedName("game_id")
    public String a;

    @SerializedName("guid")
    public String b;

    @SerializedName("nick_name")
    public String c;

    @SerializedName("server_id")
    public Long d;

    @SerializedName("server_name")
    public String e;

    @SerializedName("avatar_icon")
    public String f;

    @SerializedName("real_role_id")
    public String g;

    @SerializedName("is_default")
    public boolean h;

    @SerializedName("role_source")
    public int i;
    public final transient ReflectiveFlexDataNode j;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.j;
    }

    public C0A9T() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = 0L;
        this.e = "";
        this.j = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("game_id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("guid", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("nick_name", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("server_id", 5, C0A2Z.LIZJ, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("server_name", 6, c260390A2g, null), new C21247917yk("role_source", 9, C260330A2a.LIZJ, null), new C21247917yk("avatar_icon", 4, c260390A2g, null), c21247917yk3, c21247917yk2, new C21247917yk("real_role_id", 7, c260390A2g, null), c21247917yk4, new C21247917yk("is_default", 8, C260360A2d.LIZJ, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0A9T.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GameCPUserInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        k = new C21247717yi(C0A9T.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0A9T(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = 0L;
        this.e = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.j = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, k);
    }
}
