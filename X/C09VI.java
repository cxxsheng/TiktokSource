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
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Deprecated(message = "已废弃，卡片结构体见ShelfCardInfo")
@ProtoMessage("webcast.data.CustomizedCardInfo")
/* renamed from: X.09VI, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09VI implements InterfaceC2508409lX {
    public static final C21247717yi o;

    @SerializedName("status")
    public Integer a;

    @SerializedName("open_url")
    public String b;

    @SerializedName("duration")
    public Long c;

    @SerializedName("card_type")
    public int d;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String e;

    @SerializedName("source")
    public long f;

    @SerializedName("punish_status")
    public int g;

    @SerializedName("start_page_query")
    public Map<String, String> h;

    @SerializedName("im_extra")
    public String i;

    @SerializedName("log_extra")
    public String j;

    @SerializedName("cover_extra")
    public String k;

    @SerializedName(Constants.APP_ID)
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final transient ReflectiveFlexDataNode f1324m;

    @SerializedName("server_timestamp")
    public String n;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f1324m;
    }

    public C09VI() {
        this.a = 0;
        this.d = 1;
        this.e = "";
        this.f = 1L;
        this.k = "";
        this.l = "";
        this.f1324m = new ReflectiveFlexDataNode(this);
        this.n = "";
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("status", 1, c260330A2a, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("open_url", 2, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("duration", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("card_type", 4, c260330A2a, null);
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_CONTENT, 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("source", 6, c0a2z, null);
        C21247917yk c21247917yk7 = new C21247917yk("punish_status", 7, c260330A2a, null);
        C21247917yk c21247917yk8 = new C21247917yk("start_page_query", 96, new C1607300ror(c260390A2g, c260390A2g), null);
        C21247917yk c21247917yk9 = new C21247917yk("im_extra", 97, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, new C21247917yk("server_timestamp", 101, c260390A2g, null), c21247917yk2, c21247917yk6, c21247917yk4, c21247917yk5, c21247917yk8, c21247917yk3, new C21247917yk("log_extra", 98, c260390A2g, null), c21247917yk9, new C21247917yk("cover_extra", 99, c260390A2g, null), new C21247917yk(Constants.APP_ID, 100, c260390A2g, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C09VI.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CustomizedCardInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        o = new C21247717yi(C09VI.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C09VI(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = 0;
        this.d = 1;
        this.e = "";
        this.f = 1L;
        this.k = "";
        this.l = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f1324m = reflectiveFlexDataNode;
        this.n = "";
        reflectiveFlexDataNode.initWith(reader, o);
        if (this.h == null) {
            this.h = new LinkedHashMap();
        }
    }
}
