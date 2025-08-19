package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.RealtimeStatusCenterResp.Tab")
/* renamed from: X.09Xm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2430309Xm implements InterfaceC2508409lX {
    public static final C21247717yi i;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("key")
    public String b;

    @SerializedName("name")
    public String c;

    @SerializedName("schema_type")
    public Integer d;

    @SerializedName("schema_url")
    public String e;

    @SerializedName("biz_schema_url")
    public String f;

    @SerializedName("biz_data")
    public String g;

    @SerializedName("biz_message")
    public String h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2430309Xm(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2430309Xm() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("key", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("schema_type", 3, C260330A2a.LIZJ, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, new C21247917yk("biz_message", 7, c260390A2g, null), new C21247917yk("schema_url", 4, c260390A2g, null), new C21247917yk("biz_schema_url", 5, c260390A2g, null), new C21247917yk("biz_data", 6, c260390A2g, null), c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2430309Xm.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.RealtimeStatusCenterResp.Tab");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(C2430309Xm.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("新的tab内容如下： \nkey: ");
        sb.append(this.b);
        sb.append("      \nname: ");
        sb.append(this.c);
        sb.append("      \nschemaType: ");
        sb.append(this.d);
        sb.append("      \nschemaUrl: ");
        sb.append(this.e);
        sb.append("      \nbizSchemaUrl: ");
        sb.append(this.f);
        sb.append("      \nrealTimeData: ");
        sb.append(this.g);
        sb.append("      \ndataChangeInfo: ");
        sb.append(this.h);
        sb.append("     \n");
        return StringBuilderCache.release(sb);
    }
}
