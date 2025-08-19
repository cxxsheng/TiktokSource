package com.bytedance.android.gamecp.host_api.model.introducecard;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.AnchorIntroducePropItem")
/* loaded from: classes51.dex */
public final class GamePropIntroduceCardItem implements InterfaceC2508409lX {
    public static final C21247717yi p;

    @SerializedName("prop_icon")
    public String a;

    @SerializedName("game_name")
    public String b;

    @SerializedName("game_id")
    public String c;

    @SerializedName("game_image")
    public String d;

    @SerializedName("prop_name")
    public String e;

    @SerializedName("prop_id")
    public String f;

    @SerializedName("prop_type")
    public Long g;

    @SerializedName("market_price")
    public Long h;

    @SerializedName("selling_price")
    public Long i;

    @SerializedName("introduce_start_time")
    public long j;

    @SerializedName("introduce_time_limit")
    public int k;

    @SerializedName("is_prop_exp_game")
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("small_icon")
    public String f5511m;
    public final transient ReflectiveFlexDataNode n;

    @SerializedName("stock_num")
    public Long o;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.n;
    }

    public GamePropIntroduceCardItem() {
        IntroduceCardType introduceCardType = IntroduceCardType.GAME;
        this.f = "";
        this.g = 1L;
        this.h = -1L;
        this.i = -1L;
        this.j = -1L;
        this.k = -1;
        this.n = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("prop_icon", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("game_name", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("game_id", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("game_image", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("prop_name", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("prop_id", 6, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("prop_type", 11, c0a2z, null);
        C21247917yk c21247917yk8 = new C21247917yk("market_price", 7, c0a2z, null);
        C21247917yk c21247917yk9 = new C21247917yk("selling_price", 8, c0a2z, null);
        C21247917yk c21247917yk10 = new C21247917yk("introduce_start_time", 9, c0a2z, null);
        C21247917yk c21247917yk11 = new C21247917yk("introduce_time_limit", 10, C260330A2a.LIZJ, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk, c21247917yk6, new C21247917yk("is_prop_exp_game", 13, C260360A2d.LIZJ, null), new C21247917yk("stock_num", 16, c0a2z, null), c21247917yk4, c21247917yk10, c21247917yk7, c21247917yk5, c21247917yk2, c21247917yk8, new C21247917yk("small_icon", 14, c260390A2g, null), c21247917yk3, c21247917yk11};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GamePropIntroduceCardItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.AnchorIntroducePropItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 14);
        p = new C21247717yi(GamePropIntroduceCardItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GamePropIntroduceCardItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IntroduceCardType introduceCardType = IntroduceCardType.GAME;
        this.f = "";
        this.g = 1L;
        this.h = -1L;
        this.i = -1L;
        this.j = -1L;
        this.k = -1;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.n = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, p);
    }
}
