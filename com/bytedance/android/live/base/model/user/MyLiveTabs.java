package com.bytedance.android.live.base.model.user;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C956070asU;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes16.dex */
public final class MyLiveTabs implements InterfaceC2508409lX {
    public static final C956070asU Companion = new Object() { // from class: X.0asU
    };
    public static final InterfaceC21248117ym<MyLiveTabs> META;
    public static final InterfaceC21252217zR meta_default_tab;
    public static final InterfaceC21252217zR meta_tabs;

    @SerializedName("default_tab")
    public String _defaultTab;

    @SerializedName("tabs")
    public List<MyLiveTab> _tabs;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MyLiveTabs(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._tabs == null) {
            this._tabs = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getDefaultTab() {
        return this._defaultTab;
    }

    public final List<MyLiveTab> getTabs() {
        return this._tabs;
    }

    public final String get_defaultTab() {
        return this._defaultTab;
    }

    public final List<MyLiveTab> get_tabs() {
        return this._tabs;
    }

    public final void setDefaultTab(String str) {
        this._defaultTab = str;
    }

    public final void setTabs(List<MyLiveTab> list) {
        this._tabs = list;
    }

    public final void set_defaultTab(String str) {
        this._defaultTab = str;
    }

    public final void set_tabs(List<MyLiveTab> list) {
        this._tabs = list;
    }

    public MyLiveTabs() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0asU] */
    static {
        C21247917yk c21247917yk = new C21247917yk("default_tab", 1, C260390A2g.LIZJ, null);
        meta_default_tab = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("tabs", 2, new C1607280rop(new C21247617yh("webcast.data.MyLiveTab")), AFLambdaS320S0000000_22.get$arr$(188));
        meta_tabs = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MyLiveTabs.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.MyLiveTabs");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(MyLiveTabs.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
