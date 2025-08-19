package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.dialog.PopViewRejectReason;
import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewComponentData;
import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewDataManager;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xbo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856330Xbo {
    public static final C856330Xbo LIZ = new C856330Xbo();

    public static boolean LIZ(String taskId, Map resultMap) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(resultMap, "resultMap");
        Lazy lazy = PizzaPopViewDataManager.LIZ;
        PizzaPopViewComponentData pizzaPopViewComponentData = (PizzaPopViewComponentData) PizzaPopViewDataManager.LIZJ().get(taskId);
        if (pizzaPopViewComponentData == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fillPizzaCommonMsg failed. taskId:");
            sb.append(taskId);
            sb.append(' ');
            C856410Xbw.LIZJ(StringBuilderCache.release(sb));
            return false;
        }
        pizzaPopViewComponentData.LIZ(resultMap);
        return true;
    }

    public static void LIZJ(String taskId, PizzaPopViewComponentData componentData) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(componentData, "componentData");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        componentData.LIZ(linkedHashMap);
        linkedHashMap.put("id", taskId);
        if (DialogMonitorHelper.INSTANCE.enableMonitor()) {
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("popview_tc_show", linkedHashMap, "com.ss.android.ugc.aweme.homepage.dialog.PizzaDialogMobHelper", "com.ss.android.ugc.aweme.homepage.dialog.PizzaDialogMobHelper", "mobPopViewShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/homepage/dialog/manager/PizzaPopViewComponentData;)V", "0");
    }

    public static void LIZIZ(String componentId, String triggerId, PopViewRejectReason rejectReason, String str) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        Intrinsics.checkNotNullParameter(rejectReason, "rejectReason");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("component_id", componentId);
        linkedHashMap.put("trigger_id", triggerId);
        linkedHashMap.put("reject_reason", String.valueOf(rejectReason.getReason()));
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("msg", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("popview_tc_reject", linkedHashMap, "com.ss.android.ugc.aweme.homepage.dialog.PizzaDialogMobHelper", "com.ss.android.ugc.aweme.homepage.dialog.PizzaDialogMobHelper", "mobPopViewReject", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/homepage/dialog/PopViewRejectReason;Ljava/lang/String;)V", "0");
    }
}
