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

@ProtoMessage("webcast.api.room.CreateInfoResponse.FansClubConfig")
/* renamed from: X.09xt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2585009xt implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("fans_club_type")
    public int a;

    @SerializedName("type_editable")
    public boolean b;

    @SerializedName("edit_disable_toast")
    public String c;

    @SerializedName("rule_page_url")
    public String d;
    public final transient ReflectiveFlexDataNode e;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public C2585009xt() {
        this.a = 1;
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("fans_club_type", 1, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("type_editable", 2, C260360A2d.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("rule_page_url", 4, c260390A2g, null), c21247917yk, new C21247917yk("edit_disable_toast", 3, c260390A2g, null), c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2585009xt.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.CreateInfoResponse.FansClubConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C2585009xt.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2585009xt(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = 1;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }
}
