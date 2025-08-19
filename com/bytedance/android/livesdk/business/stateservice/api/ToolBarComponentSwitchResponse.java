package com.bytedance.android.livesdk.business.stateservice.api;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2515009mb;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData;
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

@ProtoMessage("webcast.api.room.ToolBarComponentSwitchResponseData")
/* loaded from: classes51.dex */
public final class ToolBarComponentSwitchResponse implements InterfaceC2508409lX {
    public static final C2515009mb Companion = new Object() { // from class: X.09mb
    };
    public static final InterfaceC21248117ym<ToolBarComponentSwitchResponse> META;
    public static final InterfaceC21252217zR meta_data;

    @SerializedName("data")
    public List<ToolbarComponentData> componentData;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ToolBarComponentSwitchResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.componentData == null) {
            this.componentData = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ToolBarComponentSwitchResponse() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09mb] */
    static {
        C21247917yk c21247917yk = new C21247917yk("data", 1, new C1607280rop(new C21247617yh("webcast.data.ToolBarComponentData")), AFLambdaS301S0000000_5.get$arr$(699));
        meta_data = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ToolBarComponentSwitchResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.ToolBarComponentSwitchResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(ToolBarComponentSwitchResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
