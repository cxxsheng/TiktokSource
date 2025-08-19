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
import com.bytedance.android.ec.common.impl.sku.SkuPanelFragment;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0DeA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348190DeA {
    public static SkuPanelFragment LIZ(FragmentManager fragmentManager, SkuParams skuParams, ISkuLiveService iSkuLiveService, IBtmModel iBtmModel, Function0 function0, Function2 function2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15) {
        String str;
        Bundle arguments;
        String strTakeIfNotEmpty;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        IVisitUnit iVisitUnit = (IVisitUnit) ECSdk.INSTANCE.getService(IVisitUnit.class);
        if (iVisitUnit != null) {
            iVisitUnit.hookToDirectCall(VisitActions.PDP_OUT_SKU.getKey(), new ALambdaS532S0200000_7(skuParams, (SkuParams) function0, (Function0<String>) 1));
        }
        CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
        String sourceBtmToken = null;
        String strCreateDurationMonitor = commerceMonitorManager.createDurationMonitor(MonitorScenes.EC_SKU_PANEL_DURATION, null);
        commerceMonitorManager.setCategory(strCreateDurationMonitor, "sku_from", skuParams.getMethod());
        String roomId = skuParams.getRoomId();
        if (roomId == null) {
            roomId = "";
        }
        commerceMonitorManager.setExtraLog(strCreateDurationMonitor, "room_id", roomId);
        String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) skuParams.getMethod(), new String[]{"_"}, false, 0, 6, (Object) null));
        if (str2 != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str2)) != null) {
            commerceMonitorManager.setCategory(strCreateDurationMonitor, "tag", strTakeIfNotEmpty);
        }
        commerceMonitorManager.startMetricDurationMonitor(strCreateDurationMonitor, MetricNames.DURATION, null);
        C338520D8t.LIZ.getClass();
        C338520D8t.LJFF(null, "ec_perf_duration_sku_panel", "initial");
        skuParams.setMonitorId(strCreateDurationMonitor);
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
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("sku_from", skuParams.getMethod()), TuplesKt.to("promotion_id", skuParams.getPromotionId()), TuplesKt.to("author_id", skuParams.getAuthorId()), TuplesKt.to("room_id", skuParams.getRoomId()));
        mapMutableMapOf.putAll(StringExtensionsKt.toMap(skuParams.asJsonDescription()));
        C338520D8t.LJ(ECHybridGsonUtilKt.toJSONObject(mapMutableMapOf));
        if (iBtmModel instanceof BtmModel) {
            sourceBtmToken = BtmSDK.INSTANCE.createJumpSourceBtmToken((BtmModel) iBtmModel);
        } else if (iBtmModel instanceof TokenModel) {
            sourceBtmToken = ((TokenModel) iBtmModel).getSourceBtmToken();
        }
        SkuPanelFragment skuPanelFragment = new SkuPanelFragment();
        if (skuPanelFragment.getArguments() == null) {
            arguments = new Bundle();
        } else {
            arguments = skuPanelFragment.getArguments();
        }
        skuPanelFragment.setArguments(arguments);
        Bundle arguments2 = skuPanelFragment.getArguments();
        if (arguments2 != null) {
            arguments2.putSerializable("sku_param", skuParams);
            arguments2.putString("source_btm_token", sourceBtmToken);
        }
        skuPanelFragment.setPromotionListEntranceInfo(function0);
        skuPanelFragment.setBehaviorCallBack(function12);
        skuPanelFragment.setAdLogCallBack(function2);
        skuPanelFragment.setFinishPlaybackPageListener(function1);
        skuPanelFragment.setLiveSkuService(iSkuLiveService);
        skuPanelFragment.setRefreshDetailInfoCallback(function13);
        skuPanelFragment.setCartListener(function14);
        skuPanelFragment.setSkuCheckResultCallback(function15);
        Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            ShoppingAsyncInflater shoppingAsyncInflater = ShoppingAsyncInflater.Companion.get(currentActivity);
            shoppingAsyncInflater.asyncInflate().addTarget(R.layout.__res_0x7f0d34ab).addTarget(R.layout.__res_0x7f0d34a5).addTarget(R.layout.__res_0x7f0d34a3).addTarget(R.layout.__res_0x7f0d349e).commit();
            shoppingAsyncInflater.asyncInflate().addTarget(R.layout.__res_0x7f0d349d).addTarget(R.layout.__res_0x7f0d34b6).addTarget(R.layout.__res_0x7f0d34af).addTarget(R.layout.__res_0x7f0d340f).addTarget(R.layout.__res_0x7f0d34a2).commit();
        }
        skuPanelFragment.showNow(fragmentManager, "EC_SKU_FRAGMENT");
        return skuPanelFragment;
    }
}
