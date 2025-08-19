package com.bytedance.android.gamecp.host_api.model.toolbar;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2547409rp;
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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.ToolBarComponentData")
/* loaded from: classes51.dex */
public final class ToolbarComponentData implements InterfaceC2508409lX {
    public static final C2547409rp Companion = new Object() { // from class: X.09rp
    };
    public static final InterfaceC21248117ym<ToolbarComponentData> META;
    public static final InterfaceC21252217zR meta_component_type;
    public static final InterfaceC21252217zR meta_extra;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String _extraData;

    @SerializedName("component_type")
    public int _id;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ToolbarComponentData(ProtoReader reader) {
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

    public final String getExtraData() {
        return this._extraData;
    }

    public final int getId() {
        return this._id;
    }

    public final String get_extraData() {
        return this._extraData;
    }

    public final int get_id() {
        return this._id;
    }

    public final void setExtraData(String str) {
        this._extraData = str;
    }

    public final void setId(int i) {
        this._id = i;
    }

    public final void set_extraData(String str) {
        this._extraData = str;
    }

    public final void set_id(int i) {
        this._id = i;
    }

    public ToolbarComponentData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09rp] */
    static {
        C21247917yk c21247917yk = new C21247917yk("component_type", 2, C260330A2a.LIZJ, null);
        meta_component_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_EXTRA, 99, C260390A2g.LIZJ, null);
        meta_extra = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ToolbarComponentData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ToolBarComponentData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ToolbarComponentData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
