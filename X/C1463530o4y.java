package X;

import Y.AObjectS332S0100000_43;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.RoomInteractData")
/* renamed from: X.0o4y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463530o4y implements InterfaceC1462390o38, InterfaceC2508409lX {

    /* renamed from: t, reason: collision with root package name */
    public static final C21247717yi f3378t;

    @SerializedName("interact_id")
    public int a;

    @SerializedName("name")
    public String b;

    @SerializedName("icon_url")
    public List<String> c;

    @SerializedName("rank")
    public long d;

    @SerializedName("group_type")
    public long e;

    @SerializedName("support_live_entrance_list")
    public List<Long> f;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String g;
    public boolean h;
    public C1462940o41 i;
    public boolean j;
    public String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f3379m;
    public int n;
    public InterfaceC1464940o7F o;
    public String p;
    public List<String> q;
    public C1464280o6B r;
    public final transient ReflectiveFlexDataNode s;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.s;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractItem(interactId=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", iconUrl=");
        sb.append(this.c);
        sb.append(", rank=");
        sb.append(this.d);
        sb.append(", groupType=");
        sb.append(this.e);
        sb.append(", supportiveEntrance=");
        sb.append(this.f);
        sb.append(", extra=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1462390o38
    public final List<Long> LIZJ() {
        return this.f;
    }

    @Override // X.InterfaceC1462390o38
    public final int LIZLLL() {
        return this.a;
    }

    @Override // X.InterfaceC1462390o38
    public final C1464280o6B LIZIZ() {
        return LIZ();
    }

    public final String LJ() {
        return C1440410nTg.LIZ(this.a, this.b, LIZ(), this.g);
    }

    public C1463530o4y() {
        this(InteractID.Unknown.getValue(), "", new ArrayList(), 0L, 0L, new ArrayList(), "");
    }

    public final int hashCode() {
        return (((this.b.hashCode() * 31) + this.c.hashCode()) * 31) + this.g.hashCode();
    }

    public final C1464280o6B LIZ() {
        if (!this.h) {
            String str = this.g;
            if (str != null && str.length() != 0) {
                try {
                    JsonObject asJsonObject = C0E5W.LIZLLL.parse(this.g).getAsJsonObject();
                    asJsonObject.addProperty("game_name", this.b);
                    asJsonObject.addProperty("anchor_live_version", Integer.valueOf(C468020IGv.LIZ));
                    C1464280o6B c1464280o6B = (C1464280o6B) GsonHelper.get().fromJson((JsonElement) asJsonObject, C1464280o6B.class);
                    this.r = c1464280o6B;
                    if (c1464280o6B != null && this.a == InteractID.EffectGame.getValue()) {
                        asJsonObject.addProperty("game_identifier", Long.valueOf(c1464280o6B.LJIIJJI()));
                    }
                    asJsonObject.toString();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.api.mo.int120", "ingaexfie", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            this.h = true;
        }
        return this.r;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("interact_id", 1, C260330A2a.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("icon_url", 3, new C1607280rop(c260390A2g), null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("rank", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("group_type", 5, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("support_live_entrance_list", 7, new C1607280rop(c0a2z), null);
        C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_EXTRA, 6, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk7, c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C1463530o4y.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.RoomInteractData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        f3378t = new C21247717yi(C1463530o4y.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1463530o4y(ProtoReader reader) {
        this(InteractID.Unknown.getValue(), "", new ArrayList(), 0L, 0L, new ArrayList(), "");
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.i = new C1462940o41(0);
        this.k = "";
        this.f3379m = "";
        this.n = -1;
        this.p = "";
        this.q = new ArrayList();
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.s = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f3378t);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1463530o4y.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.api.model.InteractItem");
        C1463530o4y c1463530o4y = (C1463530o4y) obj;
        if (Intrinsics.areEqual(this.b, c1463530o4y.b) && Intrinsics.areEqual(this.c, c1463530o4y.c) && Intrinsics.areEqual(LJ(), c1463530o4y.LJ())) {
            return true;
        }
        return false;
    }

    public C1463530o4y(int i, String name, List<String> iconUrl, long j, long j2, List<Long> list, String extra) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.a = i;
        this.b = name;
        this.c = iconUrl;
        this.d = j;
        this.e = j2;
        this.f = list;
        this.g = extra;
        this.i = new C1462940o41(0);
        this.k = "";
        this.f3379m = "";
        this.n = -1;
        this.p = "";
        this.q = new ArrayList();
        this.s = new ReflectiveFlexDataNode(this);
    }
}
