package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.DistributionStatusMessage")
/* renamed from: X.0AG6, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AG6 implements InterfaceC2508409lX {
    public static final C21247717yi i;

    @SerializedName("anchor_uid")
    public Long a;

    @SerializedName("room_id")
    public Long b;

    @SerializedName("distribution_status")
    public Integer c;

    @SerializedName("notify_type")
    public Integer d;

    @SerializedName("live_status")
    public Integer e;

    @SerializedName("event_time_ms")
    public Long f;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> g;
    public final transient ReflectiveFlexDataNode h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0AG6(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.h = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.h;
    }

    public C0AG6() {
        this.h = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("anchor_uid", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("room_id", 2, c0a2z, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("distribution_status", 3, c260330A2a, null);
        C21247917yk c21247917yk4 = new C21247917yk("notify_type", 4, c260330A2a, null);
        C21247917yk c21247917yk5 = new C21247917yk("live_status", 5, c260330A2a, null);
        C21247917yk c21247917yk6 = new C21247917yk("event_time_ms", 6, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk, new C21247917yk(MiPushMessage.KEY_EXTRA, 7, new C1607300ror(c260390A2g, c260390A2g), null), c21247917yk6, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0AG6.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.DistributionStatusMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(C0AG6.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
