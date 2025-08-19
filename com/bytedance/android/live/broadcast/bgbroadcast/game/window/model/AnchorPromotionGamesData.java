package com.bytedance.android.live.broadcast.bgbroadcast.game.window.model;

import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2514009mR;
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
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.GetAnchorPromotionGamesResponse.Data")
/* loaded from: classes51.dex */
public final class AnchorPromotionGamesData implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("online_games")
    public Map<String, AnchorPromotionGamesInfo> a;

    @SerializedName("offline_games")
    public Map<String, AnchorPromotionGamesInfo> b;

    @SerializedName("prop_games")
    public Map<String, AnchorPromotionGamesInfo> c;

    @SerializedName("team_play_entrances")
    public Map<String, C2514009mR> d;
    public final transient ReflectiveFlexDataNode e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorPromotionGamesData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public AnchorPromotionGamesData() {
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("online_games", 1, new C1607300ror(c260390A2g, new C21247617yh("webcast.gamecp.api.PromotedGame")), AFLambdaS301S0000000_5.get$arr$(421)), new C21247917yk("team_play_entrances", 5, new C1607300ror(c260390A2g, new C21247617yh("webcast.gamecp.api.TeamPlayEntrance")), AFLambdaS301S0000000_5.get$arr$(423)), new C21247917yk("offline_games", 2, new C1607300ror(c260390A2g, new C21247617yh("webcast.gamecp.api.PromotedGame")), AFLambdaS301S0000000_5.get$arr$(420)), new C21247917yk("prop_games", 4, new C1607300ror(c260390A2g, new C21247617yh("webcast.gamecp.api.PromotedGame")), AFLambdaS301S0000000_5.get$arr$(422))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorPromotionGamesData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GetAnchorPromotionGamesResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(AnchorPromotionGamesData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
