package X;

import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionExtensionKt;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ChF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324620ChF {
    public static void LIZ(AnchorV4Adapter anchorV4Adapter, C319600CXz c319600CXz) {
        Object obj;
        Intrinsics.checkNotNullParameter(anchorV4Adapter, "anchorV4Adapter");
        if (c319600CXz == null) {
            return;
        }
        Map<String, Object> globalData = anchorV4Adapter.I.getGlobalData();
        if (globalData == null || (obj = globalData.get("title_single_line")) == null) {
            obj = Boolean.FALSE;
        }
        if (Intrinsics.areEqual(Boolean.valueOf(c319600CXz.LIZ), obj)) {
            return;
        }
        Map updateMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("title_single_line", Boolean.valueOf(c319600CXz.LIZ)));
        List<String> list = c319600CXz.LIZIZ;
        Intrinsics.checkNotNullParameter(updateMap, "updateMap");
        SlcContext slcContext = anchorV4Adapter.I;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> globalData2 = anchorV4Adapter.I.getGlobalData();
        if (globalData2 != null) {
            linkedHashMap.putAll(globalData2);
        }
        linkedHashMap.putAll(updateMap);
        slcContext.setGlobalData(linkedHashMap);
        if (list != null) {
            for (String str : list) {
                ActionContext actionContext = anchorV4Adapter.I.getActionContext();
                if (actionContext != null) {
                    C324500Ch3 c324500Ch3 = C0CXH.LIZLLL;
                    Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("empty_refresh_event", Boolean.TRUE));
                    c324500Ch3.getClass();
                    SlcCommonAction slcCommonActionLIZ = C324500Ch3.LIZ(str, null, mapMapOf);
                    ActionUIContext actionUIContext = new ActionUIContext(null, null, null, 4, null);
                    ActionExtensionKt.setSlcContext(actionUIContext, anchorV4Adapter.I);
                    actionContext.handleAction(slcCommonActionLIZ, actionUIContext, null);
                }
            }
        }
    }
}
