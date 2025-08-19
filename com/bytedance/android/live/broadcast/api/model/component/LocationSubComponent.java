package com.bytedance.android.live.broadcast.api.model.component;

import X.C1463820o5R;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.TopAreaComponent.LocationSubComponent")
/* loaded from: classes25.dex */
public final class LocationSubComponent implements InterfaceC2508409lX {
    public static final C1463820o5R Companion = new Object() { // from class: X.0o5R
    };
    public static final InterfaceC21248117ym<LocationSubComponent> META;
    public static final InterfaceC21252217zR meta_base;

    @SerializedName("base")
    public BaseComponentModel base;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocationSubComponent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public LocationSubComponent() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0o5R] */
    static {
        C21247917yk c21247917yk = new C21247917yk("base", 1, new C21247617yh("webcast.api.room.BaseComponent"), AFLambdaS328S0000000_30.get$arr$(80));
        meta_base = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LocationSubComponent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.TopAreaComponent.LocationSubComponent");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(LocationSubComponent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
