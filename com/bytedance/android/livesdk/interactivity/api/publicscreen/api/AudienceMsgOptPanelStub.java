package com.bytedance.android.livesdk.interactivity.api.publicscreen.api;

import X.C1583490rCS;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.AudienceMsgOptPanel")
/* loaded from: classes27.dex */
public final class AudienceMsgOptPanelStub extends C1583490rCS implements InterfaceC2508409lX {
    public static final C21247717yi c;
    public final transient ReflectiveFlexDataNode b = new ReflectiveFlexDataNode(this);

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("item_list", 1, new C1607280rop(new C21247617yh("webcast.data.AudienceMsgOptPanel.OptItem")), AFLambdaS330S0000000_32.get$arr$(259))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AudienceMsgOptPanelStub.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AudienceMsgOptPanel");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(AudienceMsgOptPanelStub.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
