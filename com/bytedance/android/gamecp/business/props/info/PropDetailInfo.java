package com.bytedance.android.gamecp.business.props.info;

import X.C0A9T;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2513309mK;
import X.C2543909rG;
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

@ProtoMessage("webcast.gamecp.api.AnchorRecommendPropDetailResponse.Data")
/* loaded from: classes51.dex */
public final class PropDetailInfo implements InterfaceC2508409lX {
    public static final C21247717yi j;

    @SerializedName("game_id")
    public String a;

    @SerializedName("game_name")
    public String b;

    @SerializedName("game_icon")
    public String c;

    @SerializedName("game_introduction")
    public String d;

    @SerializedName("game_prop")
    public GamePropInfo e;

    @SerializedName("user_info")
    public C0A9T f;

    @SerializedName("user_info_stats")
    public C2513309mK g;

    @SerializedName("user_claim_coupons")
    public List<C2543909rG> h;
    public final transient ReflectiveFlexDataNode i;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.i;
    }

    public PropDetailInfo() {
        this.a = "";
        this.b = "";
        this.d = "";
        this.h = new ArrayList();
        this.i = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("game_id", 2, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("game_name", 3, c260390A2g, null), new C21247917yk("game_icon", 5, c260390A2g, null), new C21247917yk("user_info", 6, new C21247617yh("webcast.gamecp.api.GameCPUserInfo"), AFLambdaS301S0000000_5.get$arr$(72)), new C21247917yk("game_introduction", 4, c260390A2g, null), new C21247917yk("game_prop", 1, new C21247617yh("webcast.gamecp.api.GamePropInfo"), AFLambdaS301S0000000_5.get$arr$(70)), new C21247917yk("user_info_stats", 7, new C21247617yh("webcast.gamecp.api.GameCPUserInfoStats"), AFLambdaS301S0000000_5.get$arr$(73)), new C21247917yk("user_claim_coupons", 8, new C1607280rop(new C21247617yh("webcast.gamecp.api.UserClaimCoupon")), AFLambdaS301S0000000_5.get$arr$(71)), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PropDetailInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.AnchorRecommendPropDetailResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(PropDetailInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PropDetailInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = "";
        this.d = "";
        this.h = new ArrayList();
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.i = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
    }
}
