package com.bytedance.android.livesdk.interactivity.api.publicscreen.api;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C261580A6v;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class AICloneConvItem implements InterfaceC2508409lX {
    public static final C261580A6v Companion = new Object() { // from class: X.0A6v
    };
    public static final InterfaceC21248117ym<AICloneConvItem> META;
    public static final InterfaceC21252217zR meta_conv_component;
    public static final InterfaceC21252217zR meta_schema;
    public static final InterfaceC21252217zR meta_tag;
    public static final InterfaceC21252217zR meta_toast;

    @SerializedName("conv_component")
    public Long _convItem;

    @SerializedName("toast")
    public String _errToast;

    @SerializedName("tag")
    public Map<String, String> _map;

    @SerializedName("schema")
    public String _schema;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICloneConvItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._map == null) {
            this._map = new LinkedHashMap();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final Long getConvItem() {
        return this._convItem;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getErrToast() {
        return this._errToast;
    }

    public final Map<String, String> getMap() {
        return this._map;
    }

    public final String getSchema() {
        return this._schema;
    }

    public final Long get_convItem() {
        return this._convItem;
    }

    public final String get_errToast() {
        return this._errToast;
    }

    public final Map<String, String> get_map() {
        return this._map;
    }

    public final String get_schema() {
        return this._schema;
    }

    public final void setConvItem(Long l) {
        this._convItem = l;
    }

    public final void setErrToast(String str) {
        this._errToast = str;
    }

    public final void setMap(Map<String, String> map) {
        this._map = map;
    }

    public final void setSchema(String str) {
        this._schema = str;
    }

    public final void set_convItem(Long l) {
        this._convItem = l;
    }

    public final void set_errToast(String str) {
        this._errToast = str;
    }

    public final void set_map(Map<String, String> map) {
        this._map = map;
    }

    public final void set_schema(String str) {
        this._schema = str;
    }

    public AICloneConvItem() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A6v] */
    static {
        C21247917yk c21247917yk = new C21247917yk("conv_component", 1, C0A2Z.LIZJ, null);
        meta_conv_component = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("schema", 2, c260390A2g, null);
        meta_schema = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("toast", 3, c260390A2g, null);
        meta_toast = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("tag", CameraPositionSearchWaitTime.DEFAULT, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_tag = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AICloneConvItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AICloneConvItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(AICloneConvItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
