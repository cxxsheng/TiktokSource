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

@ProtoMessage("webcast.im.SimpleGameInfo")
/* renamed from: X.09an, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2441809an implements InterfaceC2508409lX {
    public static final C21247717yi l;

    @SerializedName("game_id")
    public String a;

    @SerializedName("stage")
    public int b;

    @SerializedName("biz_type")
    public int c;

    @SerializedName("biz_id")
    public String d;

    @SerializedName("biz_mode")
    public String e;

    @SerializedName("biz_extra")
    public String f;

    @SerializedName("game_attr")
    public String g;

    @SerializedName("game_name")
    public String h;

    @SerializedName("component_extra")
    public String i;

    @SerializedName("is_introduce")
    public boolean j;
    public final transient ReflectiveFlexDataNode k;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.k;
    }

    public C2441809an() {
        this.c = -1;
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.k = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("game_id", 1, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("stage", 2, c260330A2a, null);
        C21247917yk c21247917yk3 = new C21247917yk("biz_type", 3, c260330A2a, null);
        C21247917yk c21247917yk4 = new C21247917yk("biz_id", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("biz_mode", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("biz_extra", 6, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("game_attr", 7, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, new C21247917yk("game_name", 11, c260390A2g, null), c21247917yk2, c21247917yk3, new C21247917yk("component_extra", 8, c260390A2g, null), new C21247917yk("is_introduce", 9, C260360A2d.LIZJ, null), c21247917yk4, c21247917yk7, c21247917yk6, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2441809an.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SimpleGameInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        l = new C21247717yi(C2441809an.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2441809an(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.c = -1;
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.k = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, l);
    }
}
