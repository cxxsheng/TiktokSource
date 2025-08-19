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

@ProtoMessage("webcast.gamecp.api.UserGiftStatus")
/* renamed from: X.09YM, reason: invalid class name */
/* loaded from: classes51.dex */
public class C09YM implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("play_id")
    public String a;

    @SerializedName("game_id")
    public String b;

    @SerializedName("hint")
    public String c;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String d;

    @SerializedName("login_days")
    public long e;

    @SerializedName("focus_index")
    public long f;
    public final transient ReflectiveFlexDataNode g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public C09YM() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("play_id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("game_id", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("hint", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_TITLE, 4, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("login_days", 6, c260330A2a, null);
        C21247917yk c21247917yk6 = new C21247917yk("focus_index", 5, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk6, c21247917yk, c21247917yk3, c21247917yk4, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C09YM.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.UserGiftStatus");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(C09YM.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C09YM(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }
}
