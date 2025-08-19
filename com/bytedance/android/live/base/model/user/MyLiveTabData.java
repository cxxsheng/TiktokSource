package com.bytedance.android.live.base.model.user;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C956100asX;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes16.dex */
public final class MyLiveTabData implements InterfaceC2508409lX {
    public static final C956100asX Companion = new Object() { // from class: X.0asX
    };
    public static final InterfaceC21248117ym<MyLiveTabData> META;
    public static final InterfaceC21252217zR meta_tab;

    @SerializedName("tab")
    public MyLiveTab _tab;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MyLiveTabData(ProtoReader reader) {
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

    public final MyLiveTab getTab() {
        return this._tab;
    }

    public final MyLiveTab get_tab() {
        return this._tab;
    }

    public final void setTab(MyLiveTab myLiveTab) {
        this._tab = myLiveTab;
    }

    public final void set_tab(MyLiveTab myLiveTab) {
        this._tab = myLiveTab;
    }

    public MyLiveTabData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0asX] */
    static {
        C21247917yk c21247917yk = new C21247917yk("tab", 1, new C21247617yh("webcast.data.MyLiveTab"), AFLambdaS320S0000000_22.get$arr$(186));
        meta_tab = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MyLiveTabData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.MyLiveTabData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(MyLiveTabData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
