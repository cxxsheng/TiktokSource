package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A0b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C259820A0b implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("rtc_ext_info")
    public String b;

    @SerializedName("live_core_ext_info")
    public String c;

    @SerializedName("rtc_user_id")
    public String d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C259820A0b(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C259820A0b() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InitRTCResponse(rtcExtInfo=");
        sb.append(this.b);
        sb.append(", liveCoreExtInfo='");
        sb.append(this.c);
        sb.append("', rtcUserId='");
        sb.append(this.d);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("rtc_ext_info", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("live_core_ext_info", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("rtc_user_id", 3, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C259820A0b.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.InitRTCResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C259820A0b.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
