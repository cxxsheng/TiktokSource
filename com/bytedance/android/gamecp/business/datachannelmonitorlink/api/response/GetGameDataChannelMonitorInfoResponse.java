package com.bytedance.android.gamecp.business.datachannelmonitorlink.api.response;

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
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.GetGameDataChannelMonitorInfoResponse.Data")
/* loaded from: classes51.dex */
public final class GetGameDataChannelMonitorInfoResponse implements InterfaceC2508409lX {
    public static final C21247717yi c;

    @SerializedName("games")
    public Map<String, GameDataChannelMonitorInfo> a;
    public final transient ReflectiveFlexDataNode b;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public GetGameDataChannelMonitorInfoResponse() {
        this.a = new HashMap();
        this.b = new ReflectiveFlexDataNode(this);
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("games", 1, new C1607300ror(C260390A2g.LIZJ, new C21247617yh("webcast.gamecp.api.GameDataChannelMonitorInfo")), AFLambdaS301S0000000_5.get$arr$(55))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetGameDataChannelMonitorInfoResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GetGameDataChannelMonitorInfoResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(GetGameDataChannelMonitorInfoResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetGameDataChannelMonitorInfoResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = new HashMap();
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, c);
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
    }
}
