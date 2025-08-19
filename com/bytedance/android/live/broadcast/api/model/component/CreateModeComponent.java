package com.bytedance.android.live.broadcast.api.model.component;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2580609xB;
import X.C260330A2a;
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
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.CreateModeComponent")
/* loaded from: classes25.dex */
public final class CreateModeComponent implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("base")
    public BaseComponentModel a;

    @SerializedName("tab_config")
    public List<C2580609xB> b;
    public final transient ReflectiveFlexDataNode c;

    @SerializedName("select_tab")
    public Integer d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CreateModeComponent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
        if (this.b == null) {
            this.b = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public CreateModeComponent() {
        this.c = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("select_tab", 3, C260330A2a.LIZJ, null), new C21247917yk("tab_config", 2, new C1607280rop(new C21247617yh("webcast.api.room.TabConfig")), AFLambdaS328S0000000_30.get$arr$(77)), new C21247917yk("base", 1, new C21247617yh("webcast.api.room.BaseComponent"), AFLambdaS328S0000000_30.get$arr$(76))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CreateModeComponent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.CreateModeComponent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(CreateModeComponent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
