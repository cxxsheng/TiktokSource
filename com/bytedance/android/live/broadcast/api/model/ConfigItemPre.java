package com.bytedance.android.live.broadcast.api.model;

import X.C1607280rop;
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
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.broadcast.CommonDot;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemBubbleInfo;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemDotInfo;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.ConfigItemPre")
/* loaded from: classes25.dex */
public final class ConfigItemPre implements InterfaceC2508409lX {
    public static final C21247717yi v;

    @SerializedName("name")
    public String a;

    @SerializedName("order")
    public int b;

    @SerializedName("text")
    public String c;

    @SerializedName("icon")
    public ImageModel d;

    @SerializedName("inner_icon")
    public ImageModel e;

    @SerializedName("selected_icon")
    public ImageModel f;

    @SerializedName("schema")
    public String g;

    @SerializedName("excluded_by_other_items")
    public List<String> h;

    @SerializedName("type")
    public int i;

    @SerializedName("button_text")
    public String j;

    @SerializedName("sub_text")
    public String k;

    @SerializedName("switch_status")
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("panel_name")
    public String f5566m;

    @SerializedName("sub_items")
    public List<GroupConfigPre> n;

    @SerializedName("show_in_sub_tabs")
    public List<Integer> o;

    @SerializedName("dot_type")
    @IgnoreProtoDecode
    public int p;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String q;

    @SerializedName("toolbar_component_type")
    public Integer r;
    public final transient ReflectiveFlexDataNode s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("bubble_info")
    public ItemBubbleInfo f5567t;

    @SerializedName("dot_info")
    public ItemDotInfo u;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.s;
    }

    public ConfigItemPre() {
        this.a = "";
        this.b = -1;
        this.c = "";
        this.g = "";
        this.j = "";
        this.k = "";
        this.f5566m = "";
        this.q = "";
        this.s = new ReflectiveFlexDataNode(this);
    }

    public final int LIZ() {
        CommonDot dot;
        Integer numValueOf;
        ItemDotInfo itemDotInfo = this.u;
        if (itemDotInfo != null && (dot = itemDotInfo.getDot()) != null && (numValueOf = Integer.valueOf(dot.getDisappearMode())) != null) {
            if (numValueOf.intValue() == 0) {
                return 3;
            }
            if (numValueOf.intValue() == 1) {
                return 2;
            }
        }
        return this.p;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("name", 1, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("order", 2, c260330A2a, null);
        C21247917yk c21247917yk3 = new C21247917yk("text", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("icon", 4, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(70));
        C21247917yk c21247917yk5 = new C21247917yk("inner_icon", 12, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(71));
        C21247917yk c21247917yk6 = new C21247917yk("selected_icon", 13, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(72));
        C21247917yk c21247917yk7 = new C21247917yk("schema", 5, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("excluded_by_other_items", 6, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk9 = new C21247917yk("type", 7, c260330A2a, null);
        C21247917yk c21247917yk10 = new C21247917yk("button_text", 8, c260390A2g, null);
        C21247917yk c21247917yk11 = new C21247917yk("sub_text", 9, c260390A2g, null);
        C21247917yk c21247917yk12 = new C21247917yk("switch_status", 10, C260360A2d.LIZJ, null);
        C21247917yk c21247917yk13 = new C21247917yk("panel_name", 14, c260390A2g, null);
        C21247917yk c21247917yk14 = new C21247917yk("sub_items", 11, new C1607280rop(new C21247617yh("webcast.api.room.GroupConfigPre")), AFLambdaS301S0000000_5.get$arr$(384));
        C21247917yk c21247917yk15 = new C21247917yk("show_in_sub_tabs", 15, new C1607280rop(c260330A2a), null);
        C21247917yk c21247917yk16 = new C21247917yk(MiPushMessage.KEY_EXTRA, 17, c260390A2g, null);
        C21247917yk c21247917yk17 = new C21247917yk("toolbar_component_type", 21, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk11, c21247917yk15, new C21247917yk("dot_info", 20, new C21247617yh("webcast.data.ItemDotInfo"), AFLambdaS301S0000000_5.get$arr$(383)), c21247917yk14, c21247917yk4, new C21247917yk("bubble_info", 19, new C21247617yh("webcast.data.ItemBubbleInfo"), AFLambdaS328S0000000_30.get$arr$(28)), c21247917yk9, c21247917yk12, c21247917yk5, c21247917yk6, c21247917yk8, c21247917yk16, c21247917yk, c21247917yk13, c21247917yk3, c21247917yk10, c21247917yk17, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ConfigItemPre.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.ConfigItemPre");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 19);
        v = new C21247717yi(ConfigItemPre.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConfigItemPre(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = -1;
        this.c = "";
        this.g = "";
        this.j = "";
        this.k = "";
        this.f5566m = "";
        this.q = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.s = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, v);
        if (this.h == null) {
            this.h = new ArrayList();
        }
        if (this.n == null) {
            this.n = new ArrayList();
        }
        if (this.o == null) {
            this.o = new ArrayList();
        }
    }
}
