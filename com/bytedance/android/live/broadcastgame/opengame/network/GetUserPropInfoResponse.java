package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2573209vz;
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

@ProtoMessage("webcast.open.api.GetPlayerPropInfoResponse.Data")
/* loaded from: classes51.dex */
public final class GetUserPropInfoResponse implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("open_id")
    public String a;

    @SerializedName("prop_info")
    public Map<Long, C2573209vz> b;
    public final transient ReflectiveFlexDataNode c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetUserPropInfoResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public GetUserPropInfoResponse() {
        this.c = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("open_id", 1, C260390A2g.LIZJ, null), new C21247917yk("prop_info", 2, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.open.api.PropStruct")), AFLambdaS301S0000000_5.get$arr$(469))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetUserPropInfoResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.GetPlayerPropInfoResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(GetUserPropInfoResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
