package com.bytedance.android.gamecp.business.props.info;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2460009dj;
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
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.GamePropInfo")
/* loaded from: classes51.dex */
public final class GamePropInfo implements InterfaceC2508409lX {
    public static final C21247717yi p;

    @SerializedName("prop_id")
    public String a;

    @SerializedName("prop_sku_id")
    public Long b;

    @SerializedName("prop_name")
    public String c;

    @SerializedName("prop_description")
    public String d;

    @SerializedName("platform_type")
    public Long e;

    @SerializedName("prop_icon")
    public String f;

    @SerializedName("selling_price")
    public Long g;

    @SerializedName("market_price")
    public Long h;

    @SerializedName("sub_items")
    public List<C2460009dj> i;

    @SerializedName("is_introducing")
    public boolean j;

    @SerializedName("guide_description")
    public String k;

    @SerializedName("guide_images")
    public List<String> l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("prop_type")
    public Long f5484m;

    @SerializedName("after_coupon_price")
    public Long n;
    public final transient ReflectiveFlexDataNode o;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.o;
    }

    public GamePropInfo() {
        this.a = "";
        this.b = 0L;
        this.c = "";
        this.d = "";
        this.e = 0L;
        this.f = "";
        this.g = 0L;
        this.h = 0L;
        this.k = "";
        this.f5484m = 0L;
        this.n = 0L;
        this.o = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("prop_id", 1, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("prop_sku_id", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("prop_name", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("prop_description", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("platform_type", 5, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("prop_icon", 6, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("selling_price", 10, c0a2z, null);
        C21247917yk c21247917yk8 = new C21247917yk("market_price", 9, c0a2z, null);
        C21247917yk c21247917yk9 = new C21247917yk("sub_items", 12, new C1607280rop(new C21247617yh("webcast.gamecp.api.SubPropItem")), AFLambdaS301S0000000_5.get$arr$(69));
        C21247917yk c21247917yk10 = new C21247917yk("is_introducing", 13, C260360A2d.LIZJ, null);
        C21247917yk c21247917yk11 = new C21247917yk("guide_description", 16, c260390A2g, null);
        C21247917yk c21247917yk12 = new C21247917yk("guide_images", 17, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk13 = new C21247917yk("prop_type", 18, c0a2z, null);
        C21247917yk c21247917yk14 = new C21247917yk("after_coupon_price", 19, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk12, c21247917yk6, c21247917yk2, c21247917yk, c21247917yk4, c21247917yk9, c21247917yk13, c21247917yk11, c21247917yk3, c21247917yk5, c21247917yk14, c21247917yk8, c21247917yk10};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GamePropInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GamePropInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 14);
        p = new C21247717yi(GamePropInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GamePropInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = 0L;
        this.c = "";
        this.d = "";
        this.e = 0L;
        this.f = "";
        this.g = 0L;
        this.h = 0L;
        this.k = "";
        this.f5484m = 0L;
        this.n = 0L;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.o = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, p);
        if (this.i == null) {
            this.i = new ArrayList();
        }
        if (this.l == null) {
            this.l = new ArrayList();
        }
    }
}
