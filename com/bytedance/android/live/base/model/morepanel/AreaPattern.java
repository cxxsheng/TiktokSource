package com.bytedance.android.live.base.model.morepanel;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2467009er;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.AreaPattern")
/* loaded from: classes51.dex */
public final class AreaPattern implements InterfaceC2508409lX {
    public static final C2467009er Companion = new C2467009er();
    public static final InterfaceC21248117ym<AreaPattern> META;
    public static final InterfaceC21252217zR meta_column_list;

    @SerializedName("column_list")
    public List<ColumnElement> _columnElements;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final List<ColumnElement> getColumnElements() {
        return this._columnElements;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final List<ColumnElement> get_columnElements() {
        return this._columnElements;
    }

    public final void setColumnElements(List<ColumnElement> list) {
        this._columnElements = list;
    }

    public final void set_columnElements(List<ColumnElement> list) {
        this._columnElements = list;
    }

    public int hashCode() {
        List<ColumnElement> columnElements = getColumnElements();
        if (columnElements != null) {
            return columnElements.hashCode();
        }
        return 0;
    }

    public AreaPattern() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._columnElements = CollectionsKt__CollectionsKt.emptyList();
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("column_list", 1, new C1607280rop(new C21247617yh("webcast.api.room.ColumnData")), AFLambdaS301S0000000_5.get$arr$(321));
        meta_column_list = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AreaPattern.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.AreaPattern");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(AreaPattern.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AreaPattern(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._columnElements = CollectionsKt__CollectionsKt.emptyList();
        getDataNode().initWith(reader, META);
        if (this._columnElements == null) {
            this._columnElements = new ArrayList();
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
        if (!Intrinsics.areEqual(AreaPattern.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.base.model.morepanel.AreaPattern");
        if (Intrinsics.areEqual(getColumnElements(), ((AreaPattern) obj).getColumnElements())) {
            return true;
        }
        return false;
    }
}
