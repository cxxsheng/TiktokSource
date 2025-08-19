package com.bytedance.android.gamecp.business.welfare.coupon.api;

import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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

@ProtoMessage("webcast.gamecp.api.UserCouponListResponse.Data")
/* loaded from: classes51.dex */
public final class UserCouponListResponse implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("user_coupons")
    public List<CouponInfo> a;

    @SerializedName("default_coupons")
    public Map<String, CouponInfo> b;
    public final transient ReflectiveFlexDataNode c;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public UserCouponListResponse() {
        this.a = new ArrayList();
        this.b = new LinkedHashMap();
        this.c = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("default_coupons", 2, new C1607300ror(C260390A2g.LIZJ, new C21247617yh("webcast.gamecp.api.UserCoupon")), AFLambdaS301S0000000_5.get$arr$(79)), new C21247917yk("user_coupons", 1, new C1607280rop(new C21247617yh("webcast.gamecp.api.UserCoupon")), AFLambdaS301S0000000_5.get$arr$(80))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(UserCouponListResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.UserCouponListResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(UserCouponListResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserCouponListResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = new ArrayList();
        this.b = new LinkedHashMap();
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
        if (this.a == null) {
            this.a = new ArrayList();
        }
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
    }
}
