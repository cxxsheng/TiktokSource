package com.bytedance.android.gamecp.business.welfare.coupon.api;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2541009qn;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.gamecp.business.GameCpInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.UserCoupon")
/* loaded from: classes51.dex */
public final class CouponInfo implements InterfaceC2508409lX {
    public static final C21247717yi i;

    @SerializedName("template_info")
    public C2541009qn a;

    @SerializedName("user_coupon_status")
    public String b;

    @SerializedName("game_info")
    public GameCpInfo c;

    @SerializedName("bind_coupon_anchor")
    public String d;

    @SerializedName("coupon_expire_left_time")
    public Long e;

    @SerializedName("bind_anchor_id")
    public Long f;

    @SerializedName("default_coupon")
    public Boolean g;
    public final transient ReflectiveFlexDataNode h;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.h;
    }

    public CouponInfo() {
        this.g = Boolean.FALSE;
        this.h = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("template_info", 1, new C21247617yh("webcast.gamecp.api.CouponTemplate"), AFLambdaS301S0000000_5.get$arr$(78));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("user_coupon_status", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("game_info", 3, new C21247617yh("webcast.gamecp.api.GameCPInfo"), AFLambdaS301S0000000_5.get$arr$(77));
        C21247917yk c21247917yk4 = new C21247917yk("bind_coupon_anchor", 4, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("coupon_expire_left_time", 5, c0a2z, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("bind_anchor_id", 6, c0a2z, null), c21247917yk4, c21247917yk, c21247917yk2, new C21247917yk("default_coupon", 7, C260360A2d.LIZJ, null), c21247917yk3, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CouponInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.UserCoupon");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(CouponInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CouponInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.g = Boolean.FALSE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.h = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
    }
}
