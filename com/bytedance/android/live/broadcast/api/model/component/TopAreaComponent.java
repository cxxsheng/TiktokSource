package com.bytedance.android.live.broadcast.api.model.component;

import X.C1463840o5T;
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

@ProtoMessage("webcast.api.room.TopAreaComponent")
/* loaded from: classes25.dex */
public final class TopAreaComponent implements InterfaceC2508409lX {
    public static final C1463840o5T Companion = new Object() { // from class: X.0o5T
    };
    public static final InterfaceC21248117ym<TopAreaComponent> META;
    public static final InterfaceC21252217zR meta_audience_limit_sub_component;
    public static final InterfaceC21252217zR meta_base;
    public static final InterfaceC21252217zR meta_cover_sub_component;
    public static final InterfaceC21252217zR meta_location_sub_component;
    public static final InterfaceC21252217zR meta_title_sub_component;
    public static final InterfaceC21252217zR meta_visibility_sub_component;

    @SerializedName("audience_limit_sub_component")
    public AudienceLimitSubComponent audienceLimitSubComponent;

    @SerializedName("base")
    public BaseComponentModel base;

    @SerializedName("cover_sub_component")
    public CoverSubComponent coverSubComponent;
    public transient FlexDataNode dataNode;

    @SerializedName("location_sub_component")
    public LocationSubComponent locationSubComponent;

    @SerializedName("title_sub_component")
    public TitleSubComponent titleSubComponent;

    @SerializedName("visibility_sub_component")
    public VisibilitySubComponent visibilitySubComponent;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TopAreaComponent(ProtoReader reader) {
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

    public TopAreaComponent() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0o5T] */
    static {
        C21247917yk c21247917yk = new C21247917yk("base", 1, new C21247617yh("webcast.api.room.BaseComponent"), AFLambdaS328S0000000_30.get$arr$(83));
        meta_base = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("title_sub_component", 2, new C21247617yh("webcast.api.room.TopAreaComponent.TitleSubComponent"), AFLambdaS328S0000000_30.get$arr$(86));
        meta_title_sub_component = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("cover_sub_component", 3, new C21247617yh("webcast.api.room.TopAreaComponent.CoverSubComponent"), AFLambdaS328S0000000_30.get$arr$(84));
        meta_cover_sub_component = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("location_sub_component", 4, new C21247617yh("webcast.api.room.TopAreaComponent.LocationSubComponent"), AFLambdaS328S0000000_30.get$arr$(85));
        meta_location_sub_component = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("visibility_sub_component", 5, new C21247617yh("webcast.api.room.TopAreaComponent.VisibilitySubComponent"), AFLambdaS328S0000000_30.get$arr$(87));
        meta_visibility_sub_component = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("audience_limit_sub_component", 6, new C21247617yh("webcast.api.room.TopAreaComponent.AudienceLimitSubComponent"), AFLambdaS328S0000000_30.get$arr$(82));
        meta_audience_limit_sub_component = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk4, c21247917yk2, c21247917yk6, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TopAreaComponent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.TopAreaComponent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(TopAreaComponent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
