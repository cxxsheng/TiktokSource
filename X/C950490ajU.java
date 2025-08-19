package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.moreliveentrance.DefaultTabPriority;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.MoreLiveEntrance")
/* renamed from: X.0ajU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950490ajU implements InterfaceC2508409lX {
    public static final C21247717yi u;
    public boolean a;
    public long b;
    public String c;
    public DefaultTabPriority d;
    public final transient ReflectiveFlexDataNode e;

    @SerializedName("name")
    public String f;

    @SerializedName("tab_type")
    public long g;

    @SerializedName("valid_time")
    public long h;

    @SerializedName("priority")
    public long i;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String j;

    @SerializedName("event_extra")
    public String k;

    @SerializedName("tab_item_id")
    public int l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("tab_item_name")
    public String f2752m;

    @SerializedName("tab_item_event")
    public String n;

    @SerializedName("guide_type")
    public String o;

    @SerializedName("entrance_type")
    public int p;

    @SerializedName("short_topic_id")
    public long q;

    @SerializedName("short_topic_content")
    public String r;

    @SerializedName("topic_id")
    public long s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("topic_content")
    public String f2753t;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public C950490ajU() {
        this.b = -1L;
        this.c = "";
        this.d = DefaultTabPriority.DEFAULT;
        this.e = new ReflectiveFlexDataNode(this);
        this.g = -1L;
        this.h = -1L;
        this.i = -1L;
        this.l = -1;
        this.p = -1;
        this.q = -1L;
        this.s = -1L;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("name", 1, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("tab_type", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("valid_time", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("priority", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_EXTRA, 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("event_extra", 6, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("tab_item_id", 7, c0a2z, null);
        C21247917yk c21247917yk8 = new C21247917yk("tab_item_name", 8, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk("tab_item_event", 9, c260390A2g, null);
        C21247917yk c21247917yk10 = new C21247917yk("guide_type", 10, c260390A2g, null);
        C21247917yk c21247917yk11 = new C21247917yk("entrance_type", 11, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk12 = new C21247917yk("short_topic_id", 12, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk6, c21247917yk4, new C21247917yk("short_topic_content", 13, c260390A2g, null), c21247917yk2, c21247917yk8, c21247917yk10, c21247917yk5, c21247917yk, new C21247917yk("topic_content", 15, c260390A2g, null), c21247917yk12, c21247917yk3, new C21247917yk("topic_id", 14, c0a2z, null), c21247917yk11, c21247917yk9};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C950490ajU.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MoreLiveEntrance");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 15);
        u = new C21247717yi(C950490ajU.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C950490ajU(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = -1L;
        this.c = "";
        this.d = DefaultTabPriority.DEFAULT;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        this.g = -1L;
        this.h = -1L;
        this.i = -1L;
        this.l = -1;
        this.p = -1;
        this.q = -1L;
        this.s = -1L;
        reflectiveFlexDataNode.initWith(reader, u);
    }
}
