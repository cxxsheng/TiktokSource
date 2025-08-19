package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.MiniPlayMeta")
/* renamed from: X.09m2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2511509m2 implements InterfaceC2508409lX {
    public static final C21247717yi l;

    @SerializedName("schema")
    public String a;

    @SerializedName("game_name")
    public String b;

    @SerializedName("icon")
    public String c;

    @SerializedName("game_id")
    public String d;

    @SerializedName(Constants.APP_ID)
    public String e;

    @SerializedName("support_live_scene")
    public List<Long> f;

    @SerializedName("version")
    public String g;

    @SerializedName("game_type")
    public int h;

    @SerializedName("developer")
    public String i;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String j;
    public final transient ReflectiveFlexDataNode k;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2511509m2(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.k = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, l);
        if (this.f == null) {
            this.f = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.k;
    }

    public C2511509m2() {
        this.k = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("schema", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("game_name", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("icon", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("game_id", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk(Constants.APP_ID, 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("support_live_scene", 6, new C1607280rop(C0A2Z.LIZJ), null);
        C21247917yk c21247917yk7 = new C21247917yk("version", 7, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("game_type", 8, C260330A2a.LIZJ, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, new C21247917yk(MiPushMessage.KEY_EXTRA, 10, c260390A2g, null), c21247917yk3, new C21247917yk("developer", 9, c260390A2g, null), c21247917yk8, c21247917yk5, c21247917yk7, c21247917yk6, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2511509m2.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.MiniPlayMeta");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        l = new C21247717yi(C2511509m2.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
