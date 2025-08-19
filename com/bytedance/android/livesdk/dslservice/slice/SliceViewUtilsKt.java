package com.bytedance.android.livesdk.dslservice.slice;

import X.C0DZ4;
import X.C1899120zPX;
import X.C2323661Fqj;
import X.C950980akH;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.ISlcElement;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.template.JsonTemplate;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS24S0000100_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class SliceViewUtilsKt {
    public static final void LIZIZ(SlcTemplateViewInfo slcTemplateViewInfo, String name, Map<String, ? extends Object> map) {
        Map<String, IAction> action;
        IAction iAction;
        HashMap map2;
        Intrinsics.checkNotNullParameter(slcTemplateViewInfo, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        ISlcElement slcElement = slcTemplateViewInfo.getSlcElement();
        if (slcElement != null && (action = slcElement.getAction()) != null && (iAction = action.get(name)) != null) {
            if (C1899120zPX.LIZ.getValue().booleanValue()) {
                Map<String, Object> dataCtx = slcTemplateViewInfo.getTemplateContext().getDataCtx();
                if ((dataCtx instanceof HashMap) && (map2 = (HashMap) dataCtx) != null) {
                    map2.put("resp", map);
                }
                slcTemplateViewInfo.getTemplateContext().dispatchAction(iAction, slcTemplateViewInfo.getView(), null, null);
                return;
            }
            slcTemplateViewInfo.getTemplateContext().dispatchAction(iAction, slcTemplateViewInfo.getView(), null, JsonTemplate.Companion.buildDataCtx(map, "resp"));
        }
    }

    public static final void LIZ(SlcTemplateViewInfo slcTemplateViewInfo, String str, Map<String, ? extends Object> map, int i) {
        Object obj;
        Map<String, ? extends Object> mapLJIILIIL;
        Intrinsics.checkNotNullParameter(slcTemplateViewInfo, "<this>");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (map == null && (str == null || (map = C950980akH.LJII(str)) == null)) {
            map = MapsKt__MapsKt.emptyMap();
        }
        Map<String, ? extends Object> mapEmptyMap = map;
        if (i == 1) {
            Map<String, Object> dataCtx = slcTemplateViewInfo.getTemplateContext().getDataCtx();
            if (dataCtx != null && (obj = dataCtx.get("data")) != null && (mapLJIILIIL = C0DZ4.LJIILIIL(obj)) != null) {
                mapLJIILIIL.putAll(map);
                mapEmptyMap = mapLJIILIIL;
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
        }
        slcTemplateViewInfo.bindData(JsonTemplate.Companion.buildDataCtx(mapEmptyMap, "data"), null);
        C2323661Fqj.LIZLLL.LIZLLL(new ALambdaS24S0000100_19(jCurrentTimeMillis, 2));
    }
}
