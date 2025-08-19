package com.bytedance.android.live.openplatform.impl.miniappanchor.api.response;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.stamp.GetEntranceResponse.Data")
/* loaded from: classes51.dex */
public final class GetEntranceResponse implements InterfaceC2508409lX {
    public static final C21247717yi c;

    @SerializedName("cells")
    public InteractEntranceCell a;
    public final transient ReflectiveFlexDataNode b;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public GetEntranceResponse() {
        this(new InteractEntranceCell(0, "", "", null, 0L, new ArrayList(), "", new ArrayList(), null, "", "", null, new ArrayList(), null, new ArrayList(), new ArrayList()));
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("cells", 1, new C21247617yh("webcast.api.stamp.InteractEntranceCell"), AFLambdaS301S0000000_5.get$arr$(663))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetEntranceResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.GetEntranceResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(GetEntranceResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public GetEntranceResponse(InteractEntranceCell interactEntranceCell) {
        this.a = interactEntranceCell;
        this.b = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetEntranceResponse(ProtoReader reader) {
        this(new InteractEntranceCell(0, "", "", null, 0L, new ArrayList(), "", new ArrayList(), null, "", "", null, new ArrayList(), null, new ArrayList(), new ArrayList()));
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, c);
    }
}
