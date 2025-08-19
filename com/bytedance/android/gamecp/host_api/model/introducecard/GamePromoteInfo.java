package com.bytedance.android.gamecp.host_api.model.introducecard;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2437709a8;
import X.C2443309b2;
import X.C2492809j1;
import X.C2494209jF;
import X.C2534909po;
import X.C2547809rt;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.GameCPShowMessage")
/* loaded from: classes51.dex */
public final class GamePromoteInfo implements InterfaceC2508409lX {
    public static final C21247717yi V;

    @SerializedName("android_sale_point")
    public String A;

    @SerializedName("prop_type")
    public Long B;

    @SerializedName("is_prop_exp_game")
    public boolean C;

    @SerializedName("mini_game_meta")
    public C2437709a8 D;

    @SerializedName("mini_play_meta")
    public C2534909po E;

    @SerializedName("support_platforms")
    public Long F;

    @SerializedName("small_icon")
    public String G;

    @SerializedName("game_introduction_url")
    public String H;

    @SerializedName("play_introduce")
    public String I;

    /* renamed from: J, reason: collision with root package name */
    @SerializedName("game_icon")
    public GameImageBundler f5507J;

    @SerializedName("cloud_game_meta")
    public C2443309b2 K;

    @SerializedName("atmosphere_content")
    public C2492809j1 L;

    @SerializedName("featured_content")
    public FeatureContentIm M;

    @SerializedName("promote_instance_id")
    public String N;

    /* renamed from: O, reason: collision with root package name */
    @SerializedName("tag")
    public GameIntroduceCardTag f5508O;

    @SerializedName("is_in_pre_download_period")
    public boolean P;

    @SerializedName("card_display_info")
    public C2547809rt Q;
    public final transient ReflectiveFlexDataNode R;

    @SerializedName("animate_start_time")
    public long S;

    @SerializedName("animate_duration")
    public long T;

    @SerializedName("prop_stock_num")
    public Long U;

    @SerializedName("type")
    public int a;

    @SerializedName("game_image")
    public String b;

    @SerializedName("game_name")
    public String c;

    @SerializedName("game_download_url")
    public String d;

    @SerializedName("game_trace_info")
    public String e;

    @SerializedName("game_tag_names")
    public List<String> f;

    @SerializedName("game_background_color")
    public String g;

    @SerializedName("introduce_time_limit")
    public int h;

    @SerializedName("introduce_start_time")
    public long i;

    @SerializedName("introduce_stop_type")
    public int j;

    @SerializedName("game_id")
    public String k;

    @SerializedName("android_version")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("company_name")
    public String f5509m;

    @SerializedName("android_authorization_url")
    public String n;

    @SerializedName("android_privacy_url")
    public String o;

    @SerializedName("download_extra")
    public String p;

    @SerializedName("prop_id")
    public String propId;

    @SerializedName("prop_name")
    public String propName;

    @SerializedName("download_count")
    public Long q;

    @SerializedName("is_show_animate")
    public boolean r;

    @SerializedName("anti_hijack_content")
    public String s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("anti_hijack_image")
    public String f5510t;

    @SerializedName("has_platform_gift")
    public boolean u;

    @SerializedName("prop_icon")
    public String v;

    @SerializedName("market_price")
    public Long w;

    @SerializedName("selling_price")
    public Long x;

    @SerializedName("reserve_item")
    public C2494209jF y;

    @SerializedName("ios_sale_point")
    public String z;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.R;
    }

    public GamePromoteInfo() {
        this.h = -1;
        this.i = -1L;
        this.j = -1;
        this.q = 0L;
        this.w = 0L;
        this.x = 0L;
        this.z = "";
        this.A = "";
        this.B = 1L;
        this.F = 0L;
        this.H = "";
        this.I = "";
        this.R = new ReflectiveFlexDataNode(this);
        this.S = 3L;
        this.T = 2L;
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("type", 1, c260330A2a, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("game_image", 3, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("game_name", 4, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("game_download_url", 5, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("game_trace_info", 6, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("game_tag_names", 7, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk7 = new C21247917yk("game_background_color", 8, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("introduce_time_limit", 9, c260330A2a, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk9 = new C21247917yk("introduce_start_time", 10, c0a2z, null);
        C21247917yk c21247917yk10 = new C21247917yk("introduce_stop_type", 11, c260330A2a, null);
        C21247917yk c21247917yk11 = new C21247917yk("game_id", 13, c260390A2g, null);
        C21247917yk c21247917yk12 = new C21247917yk("android_version", 22, c260390A2g, null);
        C21247917yk c21247917yk13 = new C21247917yk("company_name", 16, c260390A2g, null);
        C21247917yk c21247917yk14 = new C21247917yk("android_authorization_url", 19, c260390A2g, null);
        C21247917yk c21247917yk15 = new C21247917yk("android_privacy_url", 18, c260390A2g, null);
        C21247917yk c21247917yk16 = new C21247917yk("download_extra", 17, c260390A2g, null);
        C21247917yk c21247917yk17 = new C21247917yk("download_count", 25, c0a2z, null);
        C21247917yk c21247917yk18 = new C21247917yk("animate_start_time", 27, c0a2z, null);
        C21247917yk c21247917yk19 = new C21247917yk("animate_duration", 28, c0a2z, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk20 = new C21247917yk("is_show_animate", 26, c260360A2d, null);
        C21247917yk c21247917yk21 = new C21247917yk("anti_hijack_content", 29, c260390A2g, null);
        C21247917yk c21247917yk22 = new C21247917yk("anti_hijack_image", 30, c260390A2g, null);
        C21247917yk c21247917yk23 = new C21247917yk("has_platform_gift", 33, c260360A2d, null);
        C21247917yk c21247917yk24 = new C21247917yk("prop_icon", 45, c260390A2g, null);
        C21247917yk c21247917yk25 = new C21247917yk("prop_name", 46, c260390A2g, null);
        C21247917yk c21247917yk26 = new C21247917yk("prop_id", 47, c260390A2g, null);
        C21247917yk c21247917yk27 = new C21247917yk("market_price", 48, c0a2z, null);
        C21247917yk c21247917yk28 = new C21247917yk("selling_price", 49, c0a2z, null);
        C21247917yk c21247917yk29 = new C21247917yk("reserve_item", 51, new C21247617yh("webcast.im.ReserveItem"), AFLambdaS301S0000000_5.get$arr$(BuildConfig.VERSION_CODE));
        C21247917yk c21247917yk30 = new C21247917yk("ios_sale_point", 31, c260390A2g, null);
        C21247917yk c21247917yk31 = new C21247917yk("android_sale_point", 58, c260390A2g, null);
        C21247917yk c21247917yk32 = new C21247917yk("prop_type", 52, c0a2z, null);
        C21247917yk c21247917yk33 = new C21247917yk("is_prop_exp_game", 54, c260360A2d, null);
        C21247917yk c21247917yk34 = new C21247917yk("mini_game_meta", 59, new C21247617yh("webcast.im.MiniGameMeta"), AFLambdaS301S0000000_5.get$arr$(119));
        C21247917yk c21247917yk35 = new C21247917yk("mini_play_meta", 61, new C21247617yh("webcast.im.MiniPlayMeta"), AFLambdaS301S0000000_5.get$arr$(120));
        C21247917yk c21247917yk36 = new C21247917yk("support_platforms", 60, c0a2z, null);
        C21247917yk c21247917yk37 = new C21247917yk("small_icon", 63, c260390A2g, null);
        C21247917yk c21247917yk38 = new C21247917yk("game_introduction_url", 64, c260390A2g, null);
        C21247917yk c21247917yk39 = new C21247917yk("play_introduce", 62, c260390A2g, null);
        C21247917yk c21247917yk40 = new C21247917yk("game_icon", 65, new C21247617yh("webcast.data.GameImageBundler"), AFLambdaS301S0000000_5.get$arr$(118));
        C21247917yk c21247917yk41 = new C21247917yk("cloud_game_meta", 66, new C21247617yh("webcast.im.CloudGameMeta"), AFLambdaS301S0000000_5.get$arr$(116));
        C21247917yk c21247917yk42 = new C21247917yk("atmosphere_content", 67, new C21247617yh("webcast.im.AtmosphereContent"), AFLambdaS301S0000000_5.get$arr$(114));
        C21247917yk c21247917yk43 = new C21247917yk("featured_content", 68, new C21247617yh("webcast.im.FeaturedContent"), AFLambdaS301S0000000_5.get$arr$(117));
        C21247917yk c21247917yk44 = new C21247917yk("prop_stock_num", 71, c0a2z, null);
        C21247917yk c21247917yk45 = new C21247917yk("promote_instance_id", 70, c260390A2g, null);
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk14, c21247917yk28, c21247917yk16, c21247917yk24, c21247917yk40, c21247917yk41, c21247917yk38, c21247917yk33, c21247917yk29, c21247917yk2, c21247917yk10, c21247917yk12, c21247917yk, c21247917yk15, c21247917yk20, c21247917yk32, c21247917yk36, new C21247917yk("is_in_pre_download_period", 74, c260360A2d, null), c21247917yk42, c21247917yk44, c21247917yk3, c21247917yk19, c21247917yk6, c21247917yk7, c21247917yk21, new C21247917yk("tag", 72, new C21247617yh("webcast.im.IntroduceCardTag"), AFLambdaS301S0000000_5.get$arr$(122)), c21247917yk11, c21247917yk30, c21247917yk5, c21247917yk26, c21247917yk39, c21247917yk23, c21247917yk9, c21247917yk4, c21247917yk35, c21247917yk17, c21247917yk25, c21247917yk31, c21247917yk34, c21247917yk43, c21247917yk18, new C21247917yk("card_display_info", 73, new C21247617yh("webcast.im.IntroduceCardDisplayInfo"), AFLambdaS301S0000000_5.get$arr$(115)), c21247917yk13, c21247917yk27, c21247917yk22, c21247917yk37, c21247917yk45, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GamePromoteInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GameCPShowMessage");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 48);
        V = new C21247717yi(GamePromoteInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GamePromoteInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.h = -1;
        this.i = -1L;
        this.j = -1;
        this.q = 0L;
        this.w = 0L;
        this.x = 0L;
        this.z = "";
        this.A = "";
        this.B = 1L;
        this.F = 0L;
        this.H = "";
        this.I = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.R = reflectiveFlexDataNode;
        this.S = 3L;
        this.T = 2L;
        reflectiveFlexDataNode.initWith(reader, V);
        if (this.f == null) {
            this.f = new ArrayList();
        }
    }
}
