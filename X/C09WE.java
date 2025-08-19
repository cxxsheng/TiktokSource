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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.GameCardInfo")
/* renamed from: X.09WE, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09WE implements InterfaceC2508409lX {
    public static final C21247717yi i;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("display_status")
    public Integer b;

    @SerializedName("status")
    public Long c;

    @SerializedName("open_url")
    public String d;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String e;

    @SerializedName(Constants.APP_ID)
    public String f;

    @SerializedName("save_time")
    public Long g;

    @SerializedName("duration")
    public Long h;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C09WE() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = 1;
        this.c = 1L;
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = 0L;
        this.h = 10L;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("display_status", 1, C260330A2a.LIZJ, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("status", 2, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("open_url", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_CONTENT, 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk(Constants.APP_ID, 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("save_time", 6, c0a2z, null);
        C21247917yk c21247917yk7 = new C21247917yk("duration", 7, c0a2z, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk6, c21247917yk3, c21247917yk5, c21247917yk, c21247917yk4, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C09WE.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GameCardInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(C09WE.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C09WE(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = 1;
        this.c = 1L;
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = 0L;
        this.h = 10L;
        reflectiveFlexDataNode.initWith(reader, i);
    }
}
