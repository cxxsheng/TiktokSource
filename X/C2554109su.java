package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gameplay.api.QueryCollectResponse.EntranceItem")
/* renamed from: X.09su, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2554109su implements InterfaceC2508409lX {
    public static final C21247717yi j;

    @SerializedName(Constants.APP_ID)
    public String a;

    @SerializedName("name")
    public String b;

    @SerializedName("icon_url")
    public String c;

    @SerializedName("version")
    public String d;

    @SerializedName("config")
    public String e;

    @SerializedName("desc")
    public String f;

    @SerializedName("can_start_by_audience")
    public boolean g;

    @SerializedName("game_category")
    public String h;
    public final transient ReflectiveFlexDataNode i;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.i;
    }

    public C2554109su() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.h = "";
        this.i = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Constants.APP_ID, 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("icon_url", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("version", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("config", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("desc", 6, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, new C21247917yk("game_category", 8, c260390A2g, null), c21247917yk2, new C21247917yk("can_start_by_audience", 7, C260360A2d.LIZJ, null), c21247917yk, c21247917yk4, c21247917yk5, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2554109su.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gameplay.api.QueryCollectResponse.EntranceItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(C2554109su.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2554109su(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.h = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.i = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
    }
}
