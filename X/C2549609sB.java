package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.broadcast.api.gamepromote.GameStageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.GameCPInfo")
/* renamed from: X.09sB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2549609sB implements InterfaceC2508409lX {
    public static final C21247717yi x;

    @SerializedName("id")
    public String a;

    @SerializedName("name")
    public String b;

    @SerializedName("status")
    public String c;

    @SerializedName("icon")
    public String d;

    @SerializedName("company")
    public String e;

    @SerializedName("publisher")
    public String f;

    @SerializedName("tags")
    public List<String> g;

    @SerializedName("android_short_url")
    public String h;

    @SerializedName("images")
    public Map<String, String> i;

    @SerializedName("introduce")
    public String j;

    @SerializedName("android_package_size")
    public String k;

    @SerializedName("android_version")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("version_code")
    public String f1331m;

    @SerializedName("android_privacy_url")
    public String n;

    @SerializedName("authorization_url")
    public String o;

    @SerializedName("package_update_time")
    public String p;

    @SerializedName("background_color")
    public String q;

    @SerializedName("android_package_name")
    public String r;

    @SerializedName("download_extra")
    public String s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("anti_hijack_content")
    public String f1332t;

    @SerializedName("anti_hijack_image")
    public String u;

    @SerializedName("game_stage")
    public int v;
    public final transient ReflectiveFlexDataNode w;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.w;
    }

    public C2549609sB() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.h = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.f1331m = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = "";
        this.w = new ReflectiveFlexDataNode(this);
    }

    public final GameStageType LIZ() {
        C2549709sC c2549709sC = GameStageType.Companion;
        Integer numValueOf = Integer.valueOf(this.v);
        c2549709sC.getClass();
        for (GameStageType gameStageType : GameStageType.values()) {
            int type = gameStageType.getType();
            if (numValueOf != null && type == numValueOf.intValue()) {
                return gameStageType;
            }
        }
        return GameStageType.NONE;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("status", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("icon", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("company", 6, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("publisher", 32, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("tags", 7, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk8 = new C21247917yk("android_short_url", 8, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk("images", 11, new C1607300ror(c260390A2g, c260390A2g), null);
        C21247917yk c21247917yk10 = new C21247917yk("introduce", 12, c260390A2g, null);
        C21247917yk c21247917yk11 = new C21247917yk("android_package_size", 17, c260390A2g, null);
        C21247917yk c21247917yk12 = new C21247917yk("android_version", 14, c260390A2g, null);
        C21247917yk c21247917yk13 = new C21247917yk("version_code", 20, c260390A2g, null);
        C21247917yk c21247917yk14 = new C21247917yk("android_privacy_url", 21, c260390A2g, null);
        C21247917yk c21247917yk15 = new C21247917yk("authorization_url", 23, c260390A2g, null);
        C21247917yk c21247917yk16 = new C21247917yk("package_update_time", 24, c260390A2g, null);
        C21247917yk c21247917yk17 = new C21247917yk("background_color", 25, c260390A2g, null);
        C21247917yk c21247917yk18 = new C21247917yk("android_package_name", 19, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("download_extra", 29, c260390A2g, null), c21247917yk9, c21247917yk11, c21247917yk16, c21247917yk10, c21247917yk15, new C21247917yk("game_stage", 47, C260330A2a.LIZJ, null), c21247917yk4, c21247917yk13, c21247917yk12, c21247917yk14, c21247917yk7, c21247917yk18, c21247917yk17, c21247917yk8, c21247917yk2, c21247917yk6, c21247917yk5, new C21247917yk("anti_hijack_content", 34, c260390A2g, null), new C21247917yk("anti_hijack_image", 35, c260390A2g, null), c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2549609sB.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GameCPInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 22);
        x = new C21247717yi(C2549609sB.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2549609sB(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.h = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.f1331m = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.w = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, x);
        if (this.g == null) {
            this.g = new ArrayList();
        }
        if (this.i == null) {
            this.i = new LinkedHashMap();
        }
    }
}
