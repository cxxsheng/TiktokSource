package com.bytedance.android.gamecp.host_api.model.introducecard;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2458309dS;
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
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.ReserveIntroduceItem")
/* loaded from: classes51.dex */
public final class ReserveIntroduceCardItem implements InterfaceC2508409lX {

    /* renamed from: t, reason: collision with root package name */
    public static final C21247717yi f5512t;

    @SerializedName("company_name")
    public String a;

    @SerializedName("atmosphere_content")
    public AtmosphereContent atmosphereContent;

    @SerializedName("android_authorization_url")
    public String b;

    @SerializedName("android_privacy_url")
    public String c;

    @SerializedName("game_tag_names")
    public List<String> d;

    @SerializedName("ios_sale_point")
    public String e;

    @SerializedName("small_icon")
    public String f;

    @SerializedName("featured_content")
    public FeatureContent featureContent;

    @SerializedName("tag")
    public C2458309dS g;

    @SerializedName("game_icon")
    public GameImageBundler gameIcon;
    public final transient ReflectiveFlexDataNode h;

    @SerializedName("game_id")
    public String i;

    @SerializedName("game_name")
    public String j;

    @SerializedName("game_image")
    public String k;

    @SerializedName("reserve_today_num")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("reserve_total_num")
    public String f5513m;

    @SerializedName("introduce_start_time")
    public long n;

    @SerializedName("introduce_time_limit")
    public int o;

    @SerializedName("reserve_status")
    public int p;

    @SerializedName("game_background_color")
    public String q;

    @SerializedName("has_platform_gift")
    public boolean r;

    @SerializedName("support_platforms")
    public Long s;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.h;
    }

    public ReserveIntroduceCardItem() {
        IntroduceCardType introduceCardType = IntroduceCardType.GAME;
        this.d = CollectionsKt__CollectionsKt.emptyList();
        this.e = "";
        this.h = new ReflectiveFlexDataNode(this);
        this.l = "0";
        this.f5513m = "0";
        this.q = "";
        this.s = 0L;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("game_id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("game_name", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("game_image", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("reserve_today_num", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("reserve_total_num", 5, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("introduce_start_time", 6, c0a2z, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("introduce_time_limit", 7, c260330A2a, null);
        C21247917yk c21247917yk8 = new C21247917yk("reserve_status", 8, c260330A2a, null);
        C21247917yk c21247917yk9 = new C21247917yk("game_background_color", 10, c260390A2g, null);
        C21247917yk c21247917yk10 = new C21247917yk("has_platform_gift", 18, C260360A2d.LIZJ, null);
        C21247917yk c21247917yk11 = new C21247917yk("support_platforms", 19, c0a2z, null);
        C21247917yk c21247917yk12 = new C21247917yk("company_name", 11, c260390A2g, null);
        C21247917yk c21247917yk13 = new C21247917yk("android_authorization_url", 14, c260390A2g, null);
        C21247917yk c21247917yk14 = new C21247917yk("android_privacy_url", 13, c260390A2g, null);
        C21247917yk c21247917yk15 = new C21247917yk("game_tag_names", 9, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk16 = new C21247917yk("ios_sale_point", 12, c260390A2g, null);
        C21247917yk c21247917yk17 = new C21247917yk("small_icon", 20, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk13, new C21247917yk("game_icon", 21, new C21247617yh("webcast.data.GameImageBundler"), AFLambdaS301S0000000_5.get$arr$(126)), c21247917yk8, c21247917yk16, c21247917yk10, c21247917yk3, c21247917yk6, c21247917yk4, c21247917yk11, c21247917yk14, new C21247917yk("atmosphere_content", 22, new C21247617yh("webcast.gamecp.api.AtmosphereContent"), AFLambdaS301S0000000_5.get$arr$(124)), c21247917yk2, new C21247917yk("featured_content", 23, new C21247617yh("webcast.gamecp.api.FeaturedContent"), AFLambdaS301S0000000_5.get$arr$(125)), c21247917yk12, c21247917yk9, c21247917yk15, c21247917yk17, new C21247917yk("tag", 25, new C21247617yh("webcast.gamecp.api.IntroduceCardTag"), AFLambdaS301S0000000_5.get$arr$(NitaOptAB.OPEN_ALL)), c21247917yk5, c21247917yk, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ReserveIntroduceCardItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.ReserveIntroduceItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 21);
        f5512t = new C21247717yi(ReserveIntroduceCardItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReserveIntroduceCardItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IntroduceCardType introduceCardType = IntroduceCardType.GAME;
        this.d = CollectionsKt__CollectionsKt.emptyList();
        this.e = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.h = reflectiveFlexDataNode;
        this.l = "0";
        this.f5513m = "0";
        this.q = "";
        this.s = 0L;
        reflectiveFlexDataNode.initWith(reader, f5512t);
        if (this.d == null) {
            this.d = new ArrayList();
        }
    }
}
