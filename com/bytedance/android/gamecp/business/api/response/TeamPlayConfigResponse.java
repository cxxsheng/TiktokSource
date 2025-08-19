package com.bytedance.android.gamecp.business.api.response;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2523009nt;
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

@ProtoMessage("webcast.gameplay.api.TeamPlayConfigResponse.Data")
/* loaded from: classes51.dex */
public final class TeamPlayConfigResponse implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("config")
    public TeamPlayConfig a;

    @SerializedName("game")
    public C2523009nt b;

    @SerializedName("room_id")
    public String c;

    @SerializedName("anchor_id")
    public String d;
    public final transient ReflectiveFlexDataNode e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TeamPlayConfigResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public TeamPlayConfigResponse() {
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("config", 1, new C21247617yh("webcast.gameplay.api.TeamPlayConfig"), AFLambdaS301S0000000_5.get$arr$(26));
        C21247917yk c21247917yk2 = new C21247917yk("game", 2, new C21247617yh("webcast.gameplay.api.TeamPlayGame"), AFLambdaS301S0000000_5.get$arr$(27));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("room_id", 3, c260390A2g, null), c21247917yk2, new C21247917yk("anchor_id", 4, c260390A2g, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TeamPlayConfigResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gameplay.api.TeamPlayConfigResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(TeamPlayConfigResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
