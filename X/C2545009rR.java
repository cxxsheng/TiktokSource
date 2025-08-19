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

@ProtoMessage("webcast.gamecp.api.GetImageXTokenResponse.Data")
/* renamed from: X.09rR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2545009rR implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("access_key_id")
    public String a;

    @SerializedName("secret_access_key")
    public String b;

    @SerializedName("session_token")
    public String c;

    @SerializedName("expired_time")
    public String d;

    @SerializedName("current_time")
    public String e;

    @SerializedName("service_id")
    public String f;
    public final transient ReflectiveFlexDataNode g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2545009rR(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public C2545009rR() {
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("access_key_id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("secret_access_key", 2, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("session_token", 3, c260390A2g, null), new C21247917yk("service_id", 6, c260390A2g, null), c21247917yk2, new C21247917yk("expired_time", 4, c260390A2g, null), new C21247917yk("current_time", 5, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2545009rR.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GetImageXTokenResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(C2545009rR.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
