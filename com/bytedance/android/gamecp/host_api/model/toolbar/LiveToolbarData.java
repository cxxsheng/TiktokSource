package com.bytedance.android.gamecp.host_api.model.toolbar;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2547109rm;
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
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.ToolBarData")
/* loaded from: classes51.dex */
public final class LiveToolbarData implements InterfaceC2508409lX {
    public static final C2547109rm Companion = new Object() { // from class: X.09rm
    };
    public static final InterfaceC21248117ym<LiveToolbarData> META;
    public static final InterfaceC21252217zR meta_entrance_list;

    @SerializedName("entrance_list")
    public List<ToolbarComponentData> _toolbarDataList;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveToolbarData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._toolbarDataList == null) {
            this._toolbarDataList = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final List<ToolbarComponentData> getToolbarDataList() {
        return this._toolbarDataList;
    }

    public final List<ToolbarComponentData> get_toolbarDataList() {
        return this._toolbarDataList;
    }

    public final void setToolbarDataList(List<ToolbarComponentData> list) {
        this._toolbarDataList = list;
    }

    public final void set_toolbarDataList(List<ToolbarComponentData> list) {
        this._toolbarDataList = list;
    }

    public LiveToolbarData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09rm] */
    static {
        C21247917yk c21247917yk = new C21247917yk("entrance_list", 1, new C1607280rop(new C21247617yh("webcast.data.ToolBarComponentData")), AFLambdaS301S0000000_5.get$arr$(128));
        meta_entrance_list = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LiveToolbarData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ToolBarData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(LiveToolbarData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
