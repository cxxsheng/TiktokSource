package com.bytedance.android.gamecp.host_api.model.introducecard;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2437509a6;
import X.C2443109b0;
import X.C2458309dS;
import X.C2535109pq;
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
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.AnchorIntroduceItem")
/* loaded from: classes51.dex */
public final class GameIntroduceCardItem implements InterfaceC2508409lX {

    /* renamed from: Y, reason: collision with root package name */
    public static final C21247717yi f5501Y;

    @SerializedName("android_version")
    public String A;

    @SerializedName("company_name")
    public String B;

    @SerializedName("android_authorization_url")
    public String C;

    @SerializedName("android_privacy_url")
    public String D;

    @SerializedName("download_extra")
    public String E;

    @SerializedName("download_count")
    public Long F;

    @SerializedName("is_show_animate")
    public boolean G;

    @SerializedName("anti_hijack_content")
    public String H;

    @SerializedName("anti_hijack_image")
    public String I;

    /* renamed from: J, reason: collision with root package name */
    @SerializedName("has_platform_gift")
    public boolean f5502J;

    @SerializedName("has_group_task")
    public boolean K;

    @SerializedName("install_user_count")
    public Long L;

    @SerializedName("to_receive_gift_count")
    public Integer M;

    @SerializedName("mini_game_meta")
    public C2437509a6 N;

    /* renamed from: O, reason: collision with root package name */
    @SerializedName("mini_play_meta")
    public C2535109pq f5503O;

    @SerializedName("support_platforms")
    public Long P;

    @SerializedName("small_icon")
    public String Q;

    @SerializedName("game_introduction_url")
    public String R;

    @SerializedName("play_introduce")
    public String S;

    @SerializedName("cloud_game_meta")
    public C2443109b0 T;

    @SerializedName("tag")
    public C2458309dS U;
    public final transient ReflectiveFlexDataNode V;

    @SerializedName("animate_start_time")
    public long W;

    /* renamed from: X, reason: collision with root package name */
    @SerializedName("animate_duration")
    public long f5504X;
    public String a;

    @SerializedName("atmosphere_content")
    public AtmosphereContent atmosphereContent;
    public JsonObject b;
    public boolean c;
    public String d;
    public int e;
    public boolean f;

    @SerializedName("featured_content")
    public FeatureContent featureContent;
    public IntroduceShowType g;

    @SerializedName("game_icon")
    public GameImageBundler gameIcon;
    public boolean h;
    public GamePropIntroduceCardItem i;

    @SerializedName("is_in_pre_download_period")
    public boolean isInPreDownloadPeriod;
    public ReserveIntroduceCardItem j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f5505m;
    public IntroduceCardDisplayInfo n;

    @SerializedName("game_image")
    public String o;

    @SerializedName("game_name")
    public String p;

    @SerializedName("promote_instance_id")
    public String promoteInstanceId;

    @SerializedName("game_download_url")
    public String q;

    @SerializedName("game_trace_info")
    public String r;

    @SerializedName("game_tag_names")
    public List<String> s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("ios_sale_point")
    public String f5506t;

    @SerializedName("android_sale_point")
    public String u;

    @SerializedName("game_background_color")
    public String v;

    @SerializedName("introduce_time_limit")
    public int w;

    @SerializedName("introduce_start_time")
    public long x;

    @SerializedName("introduce_stop_type")
    public int y;

    @SerializedName("game_id")
    public String z;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.V;
    }

    public final String getIntroduceCardNew() {
        return this.d;
    }

    public final String getRoomID() {
        return this.a;
    }

    public final boolean isTimerIntercepted() {
        return this.c;
    }

    public GameIntroduceCardItem() {
        this.a = "";
        this.g = IntroduceShowType.MANUAL;
        this.f5505m = "";
        this.w = -1;
        this.x = -1L;
        this.y = -1;
        this.F = 0L;
        this.L = 0L;
        this.M = 0;
        this.P = 0L;
        this.R = "";
        this.S = "";
        this.U = new C2458309dS(null, null);
        this.V = new ReflectiveFlexDataNode(this);
        this.W = 3L;
        this.f5504X = 5L;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("game_image", 2, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("game_name", 3, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("game_download_url", 4, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("game_trace_info", 5, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("game_tag_names", 6, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk6 = new C21247917yk("ios_sale_point", 29, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("android_sale_point", 37, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("game_background_color", 7, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk9 = new C21247917yk("introduce_time_limit", 8, c260330A2a, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk10 = new C21247917yk("introduce_start_time", 9, c0a2z, null);
        C21247917yk c21247917yk11 = new C21247917yk("introduce_stop_type", 10, c260330A2a, null);
        C21247917yk c21247917yk12 = new C21247917yk("game_id", 12, c260390A2g, null);
        C21247917yk c21247917yk13 = new C21247917yk("android_version", 20, c260390A2g, null);
        C21247917yk c21247917yk14 = new C21247917yk("company_name", 14, c260390A2g, null);
        C21247917yk c21247917yk15 = new C21247917yk("android_authorization_url", 17, c260390A2g, null);
        C21247917yk c21247917yk16 = new C21247917yk("android_privacy_url", 16, c260390A2g, null);
        C21247917yk c21247917yk17 = new C21247917yk("download_extra", 15, c260390A2g, null);
        C21247917yk c21247917yk18 = new C21247917yk("download_count", 23, c0a2z, null);
        C21247917yk c21247917yk19 = new C21247917yk("animate_start_time", 25, c0a2z, null);
        C21247917yk c21247917yk20 = new C21247917yk("animate_duration", 26, c0a2z, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk21 = new C21247917yk("is_show_animate", 24, c260360A2d, null);
        C21247917yk c21247917yk22 = new C21247917yk("anti_hijack_content", 27, c260390A2g, null);
        C21247917yk c21247917yk23 = new C21247917yk("anti_hijack_image", 28, c260390A2g, null);
        C21247917yk c21247917yk24 = new C21247917yk("has_platform_gift", 31, c260360A2d, null);
        C21247917yk c21247917yk25 = new C21247917yk("has_group_task", 33, c260360A2d, null);
        C21247917yk c21247917yk26 = new C21247917yk("install_user_count", 35, c0a2z, null);
        C21247917yk c21247917yk27 = new C21247917yk("to_receive_gift_count", 36, c260330A2a, null);
        C21247917yk c21247917yk28 = new C21247917yk("mini_game_meta", 38, new C21247617yh("webcast.gamecp.api.MiniGameMeta"), AFLambdaS301S0000000_5.get$arr$(105));
        C21247917yk c21247917yk29 = new C21247917yk("mini_play_meta", 40, new C21247617yh("webcast.gamecp.api.MiniPlayMeta"), AFLambdaS301S0000000_5.get$arr$(106));
        C21247917yk c21247917yk30 = new C21247917yk("support_platforms", 39, c0a2z, null);
        C21247917yk c21247917yk31 = new C21247917yk("small_icon", 42, c260390A2g, null);
        C21247917yk c21247917yk32 = new C21247917yk("game_introduction_url", 43, c260390A2g, null);
        C21247917yk c21247917yk33 = new C21247917yk("play_introduce", 41, c260390A2g, null);
        C21247917yk c21247917yk34 = new C21247917yk("game_icon", 44, new C21247617yh("webcast.data.GameImageBundler"), AFLambdaS301S0000000_5.get$arr$(104));
        C21247917yk c21247917yk35 = new C21247917yk("cloud_game_meta", 45, new C21247617yh("webcast.gamecp.api.CloudGameMeta"), AFLambdaS301S0000000_5.get$arr$(102));
        C21247917yk c21247917yk36 = new C21247917yk("atmosphere_content", 46, new C21247617yh("webcast.gamecp.api.AtmosphereContent"), AFLambdaS301S0000000_5.get$arr$(101));
        C21247917yk c21247917yk37 = new C21247917yk("featured_content", 47, new C21247617yh("webcast.gamecp.api.FeaturedContent"), AFLambdaS301S0000000_5.get$arr$(103));
        C21247917yk c21247917yk38 = new C21247917yk("promote_instance_id", 49, c260390A2g, null);
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk15, c21247917yk17, c21247917yk34, c21247917yk35, c21247917yk32, c21247917yk27, c21247917yk, c21247917yk11, c21247917yk13, c21247917yk16, c21247917yk21, c21247917yk30, new C21247917yk("is_in_pre_download_period", 51, c260360A2d, null), c21247917yk36, c21247917yk2, c21247917yk20, c21247917yk25, c21247917yk5, c21247917yk8, c21247917yk22, new C21247917yk("tag", 50, new C21247617yh("webcast.gamecp.api.IntroduceCardTag"), AFLambdaS301S0000000_5.get$arr$(107)), c21247917yk12, c21247917yk6, c21247917yk4, c21247917yk33, c21247917yk24, c21247917yk10, c21247917yk26, c21247917yk3, c21247917yk29, c21247917yk18, c21247917yk7, c21247917yk28, c21247917yk37, c21247917yk19, c21247917yk14, c21247917yk23, c21247917yk31, c21247917yk38, c21247917yk9};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameIntroduceCardItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.AnchorIntroduceItem");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 40);
        f5501Y = new C21247717yi(GameIntroduceCardItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setAutoDownload(String str) {
        this.l = str;
    }

    public final void setIntroduceCardNew(String str) {
        this.d = str;
    }

    public final void setRoomID(String str) {
        this.a = str;
    }

    public final void setTimerIntercepted(boolean z) {
        this.c = z;
    }

    public final void setLynxUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f5505m = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameIntroduceCardItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.g = IntroduceShowType.MANUAL;
        this.f5505m = "";
        this.w = -1;
        this.x = -1L;
        this.y = -1;
        this.F = 0L;
        this.L = 0L;
        this.M = 0;
        this.P = 0L;
        this.R = "";
        this.S = "";
        this.U = new C2458309dS(null, null);
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.V = reflectiveFlexDataNode;
        this.W = 3L;
        this.f5504X = 5L;
        reflectiveFlexDataNode.initWith(reader, f5501Y);
        if (this.s == null) {
            this.s = new ArrayList();
        }
    }
}
