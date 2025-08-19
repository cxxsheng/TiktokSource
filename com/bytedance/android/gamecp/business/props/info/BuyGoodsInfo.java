package com.bytedance.android.gamecp.business.props.info;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2543609rD;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.GameCPBuyGoodsResponse.Data")
/* loaded from: classes51.dex */
public final class BuyGoodsInfo implements InterfaceC2508409lX {
    public static final C21247717yi j;

    @SerializedName("order_id")
    public String a;

    @SerializedName("order_create_time")
    public Long b;

    @SerializedName("payment_id")
    public String c;

    @SerializedName("cashier_param")
    public String d;

    @SerializedName("cashier_type")
    public String e;

    @SerializedName("pay_result_link")
    public String f;

    @SerializedName("order_detail_link")
    public String g;

    @SerializedName("check_result")
    public C2543609rD h;
    public final transient ReflectiveFlexDataNode i;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.i;
    }

    public BuyGoodsInfo() {
        this.a = "";
        this.b = 0L;
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.i = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("order_id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("order_create_time", 8, C0A2Z.LIZJ, null);
        C21247917yk c21247917yk3 = new C21247917yk("payment_id", 2, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("cashier_param", 3, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("cashier_type", 4, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("pay_result_link", 6, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("order_detail_link", 7, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, new C21247917yk("check_result", 5, new C21247617yh("webcast.gamecp.api.GameCPBuyGoodsResponse.CheckResultInfo"), AFLambdaS301S0000000_5.get$arr$(67)), c21247917yk7, c21247917yk3, c21247917yk5, c21247917yk, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BuyGoodsInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GameCPBuyGoodsResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(BuyGoodsInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BuyGoodsInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = 0L;
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.i = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
    }
}
