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

@ProtoMessage("webcast.gamecp.api.GetRoomPromoteDataForLiveScreenResponse.Data")
/* renamed from: X.09p3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2530209p3 implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("today_download_count")
    public Integer a;

    @SerializedName("not_install_count_of_online_user")
    public Integer b;

    @SerializedName("has_download_count_permission")
    public Boolean c;

    @SerializedName("has_install_count_permission")
    public Boolean d;

    @SerializedName("is_show_diagnose_tips")
    public Boolean e;
    public final transient ReflectiveFlexDataNode f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public C2530209p3() {
        this.a = 0;
        this.b = 0;
        Boolean bool = Boolean.FALSE;
        this.c = bool;
        this.d = bool;
        this.e = bool;
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("today_download_count", 1, c260330A2a, null);
        C21247917yk c21247917yk2 = new C21247917yk("not_install_count_of_online_user", 3, c260330A2a, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, new C21247917yk("has_download_count_permission", 7, c260360A2d, null), new C21247917yk("has_install_count_permission", 6, c260360A2d, null), new C21247917yk("is_show_diagnose_tips", 5, c260360A2d, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2530209p3.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GetRoomPromoteDataForLiveScreenResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C2530209p3.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2530209p3(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = 0;
        this.b = 0;
        Boolean bool = Boolean.FALSE;
        this.c = bool;
        this.d = bool;
        this.e = bool;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
