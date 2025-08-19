package com.bytedance.android.ecom.arch.slice.action;

import X.C0DZ4;
import com.bytedance.android.ecom.arch.slice.render.elements.SlcTypeAdapterFactory;
import com.bytedance.android.ecom.arch.slice.template.JsonTemplate;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(SlcTypeAdapterFactory.class)
/* loaded from: classes53.dex */
public final class SlcCommonAction implements IAction {
    public static final Companion Companion = new Companion();
    public final List<IAction> actions;
    public final Map<String, Object> data;
    public boolean hasDynamicProp;

    @Override // com.bytedance.android.ecom.arch.slice.action.IAction
    public List<IAction> getActions() {
        return this.actions;
    }

    public final Map<String, Object> getData() {
        return this.data;
    }

    public final boolean getHasDynamicProp() {
        return this.hasDynamicProp;
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.IAction
    public float getExposureThreshold() {
        return C0DZ4.LIZJ(0.0f, this.data.get("exposure_threshold"));
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.IAction
    public Map<String, Object> getParams() {
        Object obj = this.data.get("fields");
        if (!(obj instanceof Map)) {
            obj = null;
        }
        return (Map) obj;
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.IAction
    public long getScrollCallbackThreshold() {
        return C0DZ4.LJIIJ(200L, this.data.get("scroll_threshold"));
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.IAction
    public boolean getDisable() {
        Object obj = this.data.get("disable");
        if (!(obj instanceof Boolean)) {
            obj = null;
        }
        return Intrinsics.areEqual(obj, Boolean.TRUE);
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.IAction
    public String getType() {
        Object obj = this.data.get("type");
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            return "__SLC_UNKNOWN__";
        }
        return str;
    }

    public final void setHasDynamicProp(boolean z) {
        this.hasDynamicProp = z;
    }

    public static final class Companion {
        public final SlcCommonAction fromMapNotNull(Map<String, ? extends Object> map) {
            return LIZIZ(map, false);
        }

        public final SlcCommonAction fromMap(Map<String, ? extends Object> map) {
            if (map != null) {
                return LIZIZ(map, false);
            }
            return null;
        }

        public static SlcCommonAction LIZ(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IAction iActionAsSlcAction = IActionKt.asSlcAction(it.next());
                if (iActionAsSlcAction != null) {
                    arrayList.add(iActionAsSlcAction);
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new SlcCommonAction(MapsKt__MapsKt.emptyMap(), arrayList, false);
        }

        public static SlcCommonAction LIZIZ(Map map, boolean z) {
            Object obj;
            ArrayList arrayList = null;
            if (map != null) {
                obj = map.get("actions");
            } else {
                obj = null;
            }
            if (!(obj instanceof List)) {
                obj = null;
            }
            List list = (List) obj;
            if (list != null) {
                arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    IAction iActionAsSlcAction = IActionKt.asSlcAction(it.next());
                    if (iActionAsSlcAction != null) {
                        arrayList.add(iActionAsSlcAction);
                    }
                }
            }
            boolean zLIZJ = false;
            if (!z) {
                JsonTemplate.Companion.getClass();
                zLIZJ = JsonTemplate.Companion.LIZJ(0, map);
            }
            return new SlcCommonAction(map, arrayList, zLIZJ);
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
        if (!Intrinsics.areEqual(SlcCommonAction.class, cls)) {
            return false;
        }
        if (obj != null) {
            SlcCommonAction slcCommonAction = (SlcCommonAction) obj;
            if (!(!Intrinsics.areEqual(this.data, slcCommonAction.data)) && !(!Intrinsics.areEqual(getActions(), slcCommonAction.getActions())) && this.hasDynamicProp == slcCommonAction.hasDynamicProp) {
                return true;
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.ecom.arch.slice.action.SlcCommonAction");
    }

    public SlcCommonAction(String str, Map<String, ? extends Object> map) {
        this(MapsKt__MapsKt.hashMapOf(TuplesKt.to("type", str), TuplesKt.to("fields", map)), null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SlcCommonAction(Map<String, ? extends Object> map, List<? extends IAction> list, boolean z) {
        this.data = map;
        this.actions = list;
        this.hasDynamicProp = z;
    }
}
