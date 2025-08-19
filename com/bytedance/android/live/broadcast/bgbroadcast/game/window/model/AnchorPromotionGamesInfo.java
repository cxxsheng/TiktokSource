package com.bytedance.android.live.broadcast.bgbroadcast.game.window.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2506709lG;
import X.C2549609sB;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.PromotedGame")
/* loaded from: classes51.dex */
public final class AnchorPromotionGamesInfo implements InterfaceC2508409lX {
    public static final C21247717yi j;

    @SerializedName("info")
    public C2549609sB a;

    @SerializedName("promotion_status")
    public String b;

    @SerializedName("upper_share_ratio")
    public String c;

    @SerializedName("down_share_ratio")
    public String d;

    @SerializedName("is_promoted_prop_game")
    public boolean e;

    @SerializedName("prop_infos")
    public PropListInfo f;

    @SerializedName("reserve_item")
    public C2506709lG g;

    @SerializedName("disable_introduce")
    public boolean h;
    public final transient ReflectiveFlexDataNode i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorPromotionGamesInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.i = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.i;
    }

    public AnchorPromotionGamesInfo() {
        this.i = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("info", 1, new C21247617yh("webcast.gamecp.api.GameCPInfo"), AFLambdaS301S0000000_5.get$arr$(424));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("promotion_status", 3, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("upper_share_ratio", 4, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("down_share_ratio", 5, c260390A2g, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("is_promoted_prop_game", 14, c260360A2d, null);
        C21247917yk c21247917yk6 = new C21247917yk("prop_infos", 12, new C21247617yh("webcast.gamecp.api.GamePropInfoList"), AFLambdaS301S0000000_5.get$arr$(425));
        C21247917yk c21247917yk7 = new C21247917yk("reserve_item", 16, new C21247617yh("webcast.gamecp.api.UserReserveItem"), AFLambdaS301S0000000_5.get$arr$(426));
        C21247917yk c21247917yk8 = new C21247917yk("disable_introduce", 26, c260360A2d, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk2, c21247917yk4, c21247917yk6, c21247917yk7, c21247917yk3, c21247917yk, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorPromotionGamesInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.PromotedGame");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(AnchorPromotionGamesInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
