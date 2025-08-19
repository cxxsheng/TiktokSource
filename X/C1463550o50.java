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

@ProtoMessage("webcast.api.room.CreateInfoResponse.Banner")
/* renamed from: X.0o50, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463550o50 implements InterfaceC2508409lX {
    public static final C21247717yi i;

    @SerializedName("area_url")
    public String a;

    @SerializedName("area_schema_url")
    public String b;

    @SerializedName("banner_id")
    public String c;

    @SerializedName("banner_type")
    public Long d;

    @SerializedName("life_cycle")
    public String e;

    @SerializedName("accessible_name")
    public String f;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> g;
    public final transient ReflectiveFlexDataNode h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1463550o50(ProtoReader reader) {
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

    public C1463550o50() {
        this.h = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("area_url", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("area_schema_url", 2, c260390A2g, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("life_cycle", 5, c260390A2g, null), new C21247917yk("banner_id", 3, c260390A2g, null), new C21247917yk("banner_type", 4, C0A2Z.LIZJ, null), new C21247917yk("accessible_name", 7, c260390A2g, null), new C21247917yk(MiPushMessage.KEY_EXTRA, 6, new C1607300ror(c260390A2g, c260390A2g), null), c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C1463550o50.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.CreateInfoResponse.Banner");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(C1463550o50.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
