package X;

import android.app.Activity;
import com.bytedance.android.ec.core.sku.SkuPerformanceOpt;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.buynow.IDebugShoppingService;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D1G, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D1G {
    public static Pair<String, String> LIZ;

    public static boolean LIZ(SkuParams skuParams) {
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        String diffTag = skuParams.getDiffTag();
        if (diffTag != null && diffTag.length() > 0) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(SkuParams skuParams, String dataString) {
        String diffTag;
        String first;
        String second;
        IDebugShoppingService iDebugShoppingServiceDebugShopping;
        String second2;
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        Intrinsics.checkNotNullParameter(dataString, "dataString");
        Map mapLIZIZ = SkuPerformanceOpt.LIZIZ();
        if (mapLIZIZ != null && Intrinsics.areEqual(mapLIZIZ.get("iesec_enable_schema_diff_report"), (Object) 1) && (diffTag = skuParams.getDiffTag()) != null && diffTag.length() > 0 && 1 != 0) {
            Pair<String, String> pair = LIZ;
            if (pair != null) {
                first = pair.getFirst();
            } else {
                first = null;
            }
            if (Intrinsics.areEqual(first, diffTag)) {
                Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    IECLocalService localService = IECLocalService.Companion.getLocalService();
                    String str = "";
                    if (localService != null && (iDebugShoppingServiceDebugShopping = localService.debugShopping()) != null) {
                        Pair<String, String> pair2 = LIZ;
                        if (pair2 == null || (second2 = pair2.getSecond()) == null) {
                            second2 = "";
                        }
                        iDebugShoppingServiceDebugShopping.diffJson(currentActivity, "ultimate_params_diff_track", second2, dataString);
                    }
                    IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
                    if (iECMonitorService != null) {
                        Pair[] pairArr = new Pair[4];
                        Pair<String, String> pair3 = LIZ;
                        if (pair3 != null && (second = pair3.getSecond()) != null) {
                            str = second;
                        }
                        pairArr[0] = TuplesKt.to("in_schema", str);
                        pairArr[1] = TuplesKt.to("out_schema", dataString);
                        pairArr[2] = TuplesKt.to("location", "ultimateBuyPanel");
                        pairArr[3] = TuplesKt.to("business", "ultimateBuy");
                        iECMonitorService.monitorEvent("schema_report", ECHybridGsonUtilKt.toJSONObject(MapsKt__MapsKt.mapOf(pairArr)), null, null);
                    }
                }
                SkuCommonLog.LIZJ("UltimateBuyDiffTest", "diff success");
                LIZ = null;
                return;
            }
            LIZ = TuplesKt.to(diffTag, dataString);
        }
    }
}
