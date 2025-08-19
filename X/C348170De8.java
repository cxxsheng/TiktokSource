package X;

import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.sku.SkuParams;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0De8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348170De8 {
    public final SkuParams LIZ;
    public int LIZIZ;

    public final void LIZ(boolean z) {
        this.LIZIZ++;
        if (z) {
            CommerceMonitorManager.INSTANCE.stopMetricDurationMonitor(this.LIZ.getMonitorId(), MetricNames.API_DURATION);
        }
    }

    public C348170De8(SkuParams skuParams) {
        String strTakeIfNotEmpty;
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        this.LIZ = skuParams;
        CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
        String strCreateDurationMonitor = commerceMonitorManager.createDurationMonitor(MonitorScenes.EC_SKU_PANEL_DURATION, null);
        commerceMonitorManager.setCategory(strCreateDurationMonitor, "sku_from", skuParams.getMethod());
        String roomId = skuParams.getRoomId();
        commerceMonitorManager.setExtraLog(strCreateDurationMonitor, "room_id", roomId == null ? "" : roomId);
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) skuParams.getMethod(), new String[]{"_"}, false, 0, 6, (Object) null));
        if (str != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str)) != null) {
            commerceMonitorManager.setCategory(strCreateDurationMonitor, "tag", strTakeIfNotEmpty);
        }
        skuParams.setMonitorId(strCreateDurationMonitor);
    }
}
