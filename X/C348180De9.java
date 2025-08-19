package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.btm.api.model.TokenModel;
import com.bytedance.android.ec.common.api.ISkuLiveService;
import com.bytedance.android.ec.common.api.debugtool.IVisitUnit;
import com.bytedance.android.ec.common.api.debugtool.VisitActions;
import com.bytedance.android.ec.common.impl.sku.SkuPanelOptimizeFragment;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0De9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348180De9 {
    public static SkuPanelOptimizeFragment LIZ(FragmentManager fragmentManager, SkuParams skuParams, ISkuLiveService iSkuLiveService, IBtmModel iBtmModel, Function0 function0, Function2 function2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15) {
        String str;
        Bundle arguments;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        IVisitUnit iVisitUnit = (IVisitUnit) ECSdk.INSTANCE.getService(IVisitUnit.class);
        if (iVisitUnit != null) {
            iVisitUnit.hookToDirectCall(VisitActions.PDP_OUT_SKU.getKey(), new ALambdaS532S0200000_7(skuParams, (SkuParams) function0, (Function0<String>) 2));
        }
        C348160De7.LJFF.put(skuParams.getMonitorId(), new C348160De7(skuParams));
        C348160De7 c348160De7LIZ = C348270DeI.LIZ(skuParams.getMonitorId());
        String sourceBtmToken = null;
        if (c348160De7LIZ != null) {
            C348170De8 c348170De8 = c348160De7LIZ.LIZIZ;
            c348170De8.getClass();
            CommerceMonitorManager.INSTANCE.startMetricDurationMonitor(c348170De8.LIZ.getMonitorId(), MetricNames.DURATION, null);
            c348160De7LIZ.LIZJ.getClass();
            C338520D8t.LIZ.getClass();
            C338520D8t.LJFF(null, "ec_perf_duration_sku_panel", "initial");
            C348110De2 c348110De2 = c348160De7LIZ.LIZLLL;
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("sku_from", c348110De2.LIZ.getMethod()), TuplesKt.to("promotion_id", c348110De2.LIZ.getPromotionId()), TuplesKt.to("author_id", c348110De2.LIZ.getAuthorId()), TuplesKt.to("room_id", c348110De2.LIZ.getRoomId()));
            mapMutableMapOf.putAll(StringExtensionsKt.toMap(c348110De2.LIZ.asJsonDescription()));
            C338520D8t.LJ(ECHybridGsonUtilKt.toJSONObject(mapMutableMapOf));
            c348160De7LIZ.LJ.getClass();
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LJIILJJIL().LJIIIZ();
        }
        if (skuParams.getSceneType() == 201) {
            str = "livesdk_ecom_sku_should_open";
        } else {
            str = "ecom_sku_should_open";
        }
        C347080DcN c347080DcN = new C347080DcN(str);
        String skuFrom = skuParams.getMethod();
        Intrinsics.checkNotNullParameter(skuFrom, "skuFrom");
        c347080DcN.LIZ("sku_from", skuFrom);
        String promotionId = skuParams.getPromotionId();
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        c347080DcN.LIZ("promotion_id", promotionId);
        String authorId = skuParams.getAuthorId();
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        c347080DcN.LIZ("author_id", authorId);
        c347080DcN.LIZ("room_id", skuParams.getRoomId());
        c347080DcN.LIZIZ();
        if (iBtmModel instanceof BtmModel) {
            sourceBtmToken = BtmSDK.INSTANCE.createJumpSourceBtmToken((BtmModel) iBtmModel);
        } else if (iBtmModel instanceof TokenModel) {
            sourceBtmToken = ((TokenModel) iBtmModel).getSourceBtmToken();
        }
        SkuPanelOptimizeFragment skuPanelOptimizeFragment = new SkuPanelOptimizeFragment();
        if (skuPanelOptimizeFragment.getArguments() == null) {
            arguments = new Bundle();
        } else {
            arguments = skuPanelOptimizeFragment.getArguments();
        }
        skuPanelOptimizeFragment.setArguments(arguments);
        Bundle arguments2 = skuPanelOptimizeFragment.getArguments();
        if (arguments2 != null) {
            arguments2.putSerializable("sku_param", skuParams);
            arguments2.putString("source_btm_token", sourceBtmToken);
        }
        skuPanelOptimizeFragment.setPromotionListEntranceInfo(function0);
        skuPanelOptimizeFragment.setBehaviorCallBack(function12);
        skuPanelOptimizeFragment.setAdLogCallBack(function2);
        skuPanelOptimizeFragment.setFinishPlaybackPageListener(function1);
        skuPanelOptimizeFragment.setLiveSkuService(iSkuLiveService);
        skuPanelOptimizeFragment.setRefreshDetailInfoCallback(function13);
        skuPanelOptimizeFragment.setCartListener(function14);
        skuPanelOptimizeFragment.setSkuCheckResultCallback(function15);
        Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            ShoppingAsyncInflater shoppingAsyncInflater = ShoppingAsyncInflater.Companion.get(currentActivity);
            shoppingAsyncInflater.asyncInflate().addTarget(R.layout.__res_0x7f0d34ac).addTarget(R.layout.__res_0x7f0d34ad).addTarget(R.layout.__res_0x7f0d34a4).addTarget(R.layout.__res_0x7f0d349f).commit();
            shoppingAsyncInflater.asyncInflate().addTarget(R.layout.__res_0x7f0d349d).addTarget(R.layout.__res_0x7f0d34b7).addTarget(R.layout.__res_0x7f0d34b1).addTarget(R.layout.__res_0x7f0d3410).addTarget(R.layout.__res_0x7f0d34a1).commit();
        }
        skuPanelOptimizeFragment.showNow(fragmentManager, "EC_SKU_FRAGMENT");
        return skuPanelOptimizeFragment;
    }
}
