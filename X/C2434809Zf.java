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

@ProtoMessage("webcast.data.ChorusAccompanist")
/* renamed from: X.09Zf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2434809Zf implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("rtc_app_id")
    public String b;

    @SerializedName("rtc_room_id")
    public String c;

    @SerializedName("rtc_user_id")
    public String d;

    @SerializedName("sub_rtc_room_id")
    public String e;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2434809Zf() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("rtc_app_id", 1, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("rtc_user_id", 3, c260390A2g, null), new C21247917yk("rtc_room_id", 2, c260390A2g, null), new C21247917yk("sub_rtc_room_id", 4, c260390A2g, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2434809Zf.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChorusAccompanist");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C2434809Zf.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2434809Zf(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        reflectiveFlexDataNode.initWith(reader, f);
    }
}
