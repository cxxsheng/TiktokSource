package com.bytedance.android.live.broadcast.api.model.component;

import X.C1463790o5O;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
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
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.CreateButtonComponent")
/* loaded from: classes25.dex */
public final class CreateButtonComponent implements InterfaceC2508409lX {
    public static final C1463790o5O Companion = new Object() { // from class: X.0o5O
    };
    public static final InterfaceC21248117ym<CreateButtonComponent> META;
    public static final InterfaceC21252217zR meta_base;
    public static final InterfaceC21252217zR meta_button_text;

    @SerializedName("base")
    public BaseComponentModel base;
    public transient FlexDataNode dataNode;

    @SerializedName("button_text")
    public Map<Integer, String> startBtnText;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CreateButtonComponent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.startBtnText == null) {
            this.startBtnText = new LinkedHashMap();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public CreateButtonComponent() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0o5O] */
    static {
        C21247917yk c21247917yk = new C21247917yk("base", 1, new C21247617yh("webcast.api.room.BaseComponent"), AFLambdaS328S0000000_30.get$arr$(75));
        meta_base = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("button_text", 2, new C1607300ror(C260330A2a.LIZJ, C260390A2g.LIZJ), null);
        meta_button_text = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CreateButtonComponent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.CreateButtonComponent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(CreateButtonComponent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
