package com.bytedance.android.gamecp.business.api.response;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2542709r4;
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

@ProtoMessage("webcast.gameplay.api.TeamPlayConfig")
/* loaded from: classes51.dex */
public final class TeamPlayConfig implements InterfaceC2508409lX {
    public static final C21247717yi c;

    @SerializedName("create_room_schema")
    public C2542709r4 a;
    public final transient ReflectiveFlexDataNode b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TeamPlayConfig(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, c);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public TeamPlayConfig() {
        this.b = new ReflectiveFlexDataNode(this);
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("create_room_schema", 3, new C21247617yh("webcast.gameplay.api.TeamPlayConfig.TeamPlayCreateRoomSchema"), AFLambdaS301S0000000_5.get$arr$(25))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TeamPlayConfig.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gameplay.api.TeamPlayConfig");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(TeamPlayConfig.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
