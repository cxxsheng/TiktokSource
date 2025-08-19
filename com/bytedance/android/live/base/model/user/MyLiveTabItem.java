package com.bytedance.android.live.base.model.user;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C956140asb;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes16.dex */
public final class MyLiveTabItem implements InterfaceC2508409lX {
    public static final C956140asb Companion = new Object() { // from class: X.0asb
    };
    public static final InterfaceC21248117ym<MyLiveTabItem> META;
    public static final InterfaceC21252217zR meta_dsl_item;
    public static final InterfaceC21252217zR meta_ui_config;

    @SerializedName("dsl_item")
    public LiveDSLContainer _dslItem;

    @SerializedName("ui_config")
    public MyLiveUIConfig _uiConfig;
    public transient FlexDataNode dataNode;
    public Integer localId;
    public Map<String, String> radius;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MyLiveTabItem(ProtoReader reader) {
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

    public final LiveDSLContainer getDslItem() {
        return this._dslItem;
    }

    public final MyLiveUIConfig getUiConfig() {
        return this._uiConfig;
    }

    public final LiveDSLContainer get_dslItem() {
        return this._dslItem;
    }

    public final MyLiveUIConfig get_uiConfig() {
        return this._uiConfig;
    }

    public final void setDslItem(LiveDSLContainer liveDSLContainer) {
        this._dslItem = liveDSLContainer;
    }

    public final void setUiConfig(MyLiveUIConfig myLiveUIConfig) {
        this._uiConfig = myLiveUIConfig;
    }

    public final void set_dslItem(LiveDSLContainer liveDSLContainer) {
        this._dslItem = liveDSLContainer;
    }

    public final void set_uiConfig(MyLiveUIConfig myLiveUIConfig) {
        this._uiConfig = myLiveUIConfig;
    }

    public final Integer getLocalId() {
        return this.localId;
    }

    public final Map<String, String> getRadius() {
        return this.radius;
    }

    public MyLiveTabItem() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0asb] */
    static {
        C21247917yk c21247917yk = new C21247917yk("ui_config", 1, new C21247617yh("webcast.data.MyLiveTabItem.UIConfig"), AFLambdaS320S0000000_22.get$arr$(187));
        meta_ui_config = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("dsl_item", 2, new C21247617yh("webcast.data.DSLContainer"), AFLambdaS301S0000000_5.get$arr$(347));
        meta_dsl_item = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MyLiveTabItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MyLiveTabItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(MyLiveTabItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setLocalId(Integer num) {
        this.localId = num;
    }

    public final void setRadius(Map<String, String> map) {
        this.radius = map;
    }
}
