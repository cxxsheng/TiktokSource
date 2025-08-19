package com.bytedance.android.gamecp.business;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2437509a6;
import X.C2450009c7;
import X.C2468509f6;
import X.C2542909r6;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.GameCPInfo")
/* loaded from: classes51.dex */
public final class GameCpInfo implements InterfaceC2508409lX {

    /* renamed from: J, reason: collision with root package name */
    public static final C21247717yi f5367J;

    @SerializedName("game_union_type")
    public Long A;

    @SerializedName("user_playing_count")
    public Long B;

    @SerializedName("is_prop_exp_game")
    public boolean C;

    @SerializedName("app_cloud_id")
    public Long D;

    @SerializedName("game_platform")
    public int E;

    @SerializedName("mini_game_meta")
    public C2437509a6 F;

    @SerializedName("is_download_support")
    public boolean G;

    @SerializedName("support_platforms")
    public Long H;
    public final transient ReflectiveFlexDataNode I;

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

    @SerializedName("tag_property")
    public List<C2468509f6> h;

    @SerializedName("android_short_url")
    public String i;

    @SerializedName("images")
    public Map<String, String> j;

    @SerializedName("introduce")
    public String k;

    @SerializedName("android_package_size")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("android_version")
    public String f5368m;

    @SerializedName("version_code")
    public String n;

    @SerializedName("android_privacy_url")
    public String o;

    @SerializedName("authorization_url")
    public String p;

    @SerializedName("package_update_time")
    public String q;

    @SerializedName("background_color")
    public String r;

    @SerializedName("android_package_name")
    public String s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("download_extra")
    public String f5369t;

    @SerializedName("anti_hijack_content")
    public String u;

    @SerializedName("anti_hijack_image")
    public String v;

    @SerializedName("image_property")
    public Map<String, C2450009c7> w;

    @SerializedName("online_time")
    public String x;

    @SerializedName("game_stage")
    public int y;

    @SerializedName("videos")
    public List<C2542909r6> z;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.I;
    }

    public GameCpInfo() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.i = "";
        this.k = "";
        this.l = "";
        this.f5368m = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = "";
        this.f5369t = "";
        this.A = 0L;
        this.B = 0L;
        this.D = 0L;
        this.H = 0L;
        this.I = new ReflectiveFlexDataNode(this);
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
        C21247917yk c21247917yk8 = new C21247917yk("tag_property", 42, new C1607280rop(new C21247617yh("webcast.gamecp.api.TagProperty")), AFLambdaS301S0000000_5.get$arr$(16));
        C21247917yk c21247917yk9 = new C21247917yk("android_short_url", 8, c260390A2g, null);
        C21247917yk c21247917yk10 = new C21247917yk("images", 11, new C1607300ror(c260390A2g, c260390A2g), null);
        C21247917yk c21247917yk11 = new C21247917yk("introduce", 12, c260390A2g, null);
        C21247917yk c21247917yk12 = new C21247917yk("android_package_size", 17, c260390A2g, null);
        C21247917yk c21247917yk13 = new C21247917yk("android_version", 14, c260390A2g, null);
        C21247917yk c21247917yk14 = new C21247917yk("version_code", 20, c260390A2g, null);
        C21247917yk c21247917yk15 = new C21247917yk("android_privacy_url", 21, c260390A2g, null);
        C21247917yk c21247917yk16 = new C21247917yk("authorization_url", 23, c260390A2g, null);
        C21247917yk c21247917yk17 = new C21247917yk("package_update_time", 24, c260390A2g, null);
        C21247917yk c21247917yk18 = new C21247917yk("background_color", 25, c260390A2g, null);
        C21247917yk c21247917yk19 = new C21247917yk("android_package_name", 19, c260390A2g, null);
        C21247917yk c21247917yk20 = new C21247917yk("download_extra", 29, c260390A2g, null);
        C21247917yk c21247917yk21 = new C21247917yk("anti_hijack_content", 34, c260390A2g, null);
        C21247917yk c21247917yk22 = new C21247917yk("anti_hijack_image", 35, c260390A2g, null);
        C21247917yk c21247917yk23 = new C21247917yk("image_property", 37, new C1607300ror(c260390A2g, new C21247617yh("webcast.gamecp.api.ImageProperty")), AFLambdaS301S0000000_5.get$arr$(14));
        C21247917yk c21247917yk24 = new C21247917yk("online_time", 46, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk25 = new C21247917yk("game_stage", 47, c260330A2a, null);
        C21247917yk c21247917yk26 = new C21247917yk("videos", 45, new C1607280rop(new C21247617yh("webcast.gamecp.api.GameCPVideoInfo")), AFLambdaS301S0000000_5.get$arr$(17));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk27 = new C21247917yk("game_union_type", 48, c0a2z, null);
        C21247917yk c21247917yk28 = new C21247917yk("user_playing_count", 39, c0a2z, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk29 = new C21247917yk("is_prop_exp_game", 50, c260360A2d, null);
        C21247917yk c21247917yk30 = new C21247917yk("app_cloud_id", 52, c0a2z, null);
        C21247917yk c21247917yk31 = new C21247917yk("game_platform", 59, c260330A2a, null);
        C21247917yk c21247917yk32 = new C21247917yk("mini_game_meta", 60, new C21247617yh("webcast.gamecp.api.MiniGameMeta"), AFLambdaS301S0000000_5.get$arr$(15));
        C21247917yk c21247917yk33 = new C21247917yk("is_download_support", 53, c260360A2d, null);
        C21247917yk c21247917yk34 = new C21247917yk("support_platforms", 61, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk20, c21247917yk17, c21247917yk29, c21247917yk4, c21247917yk26, c21247917yk27, c21247917yk13, c21247917yk15, c21247917yk34, c21247917yk24, c21247917yk5, c21247917yk21, c21247917yk, c21247917yk30, c21247917yk10, c21247917yk12, c21247917yk31, c21247917yk11, c21247917yk16, c21247917yk25, c21247917yk14, c21247917yk33, c21247917yk7, c21247917yk28, c21247917yk19, c21247917yk32, c21247917yk18, c21247917yk9, c21247917yk2, c21247917yk23, c21247917yk6, c21247917yk22, c21247917yk8, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameCpInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GameCPInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 34);
        f5367J = new C21247717yi(GameCpInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameCpInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.i = "";
        this.k = "";
        this.l = "";
        this.f5368m = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = "";
        this.f5369t = "";
        this.A = 0L;
        this.B = 0L;
        this.D = 0L;
        this.H = 0L;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.I = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f5367J);
        if (this.g == null) {
            this.g = new ArrayList();
        }
        if (this.h == null) {
            this.h = new ArrayList();
        }
        if (this.j == null) {
            this.j = new LinkedHashMap();
        }
        if (this.w == null) {
            this.w = new LinkedHashMap();
        }
        if (this.z == null) {
            this.z = new ArrayList();
        }
    }
}
