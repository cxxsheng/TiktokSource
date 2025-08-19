package com.bytedance.android.live.base.model.morepanel;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2466909eq;
import X.C260330A2a;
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
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.ColumnData")
/* loaded from: classes51.dex */
public final class ColumnElement implements InterfaceC2508409lX {
    public static final C2466909eq Companion = new C2466909eq();
    public static final InterfaceC21248117ym<ColumnElement> META;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_widget_ids;

    @SerializedName("type")
    public Integer _type;

    @SerializedName("widget_ids")
    public List<Integer> _widgetIds;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Integer getType() {
        return this._type;
    }

    public final List<Integer> getWidgetIds() {
        return this._widgetIds;
    }

    public final Integer get_type() {
        return this._type;
    }

    public final List<Integer> get_widgetIds() {
        return this._widgetIds;
    }

    public final void setType(Integer num) {
        this._type = num;
    }

    public final void setWidgetIds(List<Integer> list) {
        this._widgetIds = list;
    }

    public final void set_type(Integer num) {
        this._type = num;
    }

    public final void set_widgetIds(List<Integer> list) {
        this._widgetIds = list;
    }

    public ColumnElement() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._widgetIds = CollectionsKt__CollectionsKt.emptyList();
        this._type = 0;
    }

    public int hashCode() {
        int iHashCode;
        List<Integer> widgetIds = getWidgetIds();
        int iIntValue = 0;
        if (widgetIds != null) {
            iHashCode = widgetIds.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        Integer type = getType();
        if (type != null) {
            iIntValue = type.intValue();
        }
        return i + iIntValue;
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("widget_ids", 2, new C1607280rop(c260330A2a), null);
        meta_widget_ids = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("type", 1, c260330A2a, null);
        meta_type = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ColumnElement.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.ColumnData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ColumnElement.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ColumnElement(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._widgetIds = CollectionsKt__CollectionsKt.emptyList();
        this._type = 0;
        getDataNode().initWith(reader, META);
        if (this._widgetIds == null) {
            this._widgetIds = new ArrayList();
        }
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(ColumnElement.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.base.model.morepanel.ColumnElement");
        ColumnElement columnElement = (ColumnElement) obj;
        if (Intrinsics.areEqual(getWidgetIds(), columnElement.getWidgetIds()) && Intrinsics.areEqual(getType(), columnElement.getType())) {
            return true;
        }
        return false;
    }
}
