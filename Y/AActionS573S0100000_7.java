package Y;

import X.C0DCU;
import X.C0E67;
import X.C337620D5h;
import X.C350840DiR;
import X.C362870E4k;
import android.content.Context;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.IMonitorService;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.vmsdk.VmSdkSetting;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.order.IBuyNowQuery;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.third.TrackParam;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentQuestionnaireLayout;
import com.bytedance.android.shopping.anchorv3.utils.OpenAppBackLogParams;
import com.bytedance.android.shopping.anchorv3.utils.OpenThirdPlatformUtil;
import com.bytedance.android.shopping.anchorv3.utils.ShoppingOpenAppBackLogWatcher;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyParams;
import com.bytedance.android.shopping.base.event.EventActionImpl;
import com.bytedance.android.shopping.buynow.container.BuyNowFragment;
import com.bytedance.android.shopping.buynow.eventcenter.handle.SelfSubmitFunction;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.android.shopping.orderlist.common.controller.OrderBottomBarHandler;
import com.bytedance.android.shopping.orderlist.list.cache.OrderCacheManager;
import com.bytedance.android.shopping.orderlist.list.cache.SingleOrderListCache;
import com.bytedance.android.shopping.orderlist.list.network.OrderListRequestViewModel;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class AActionS573S0100000_7 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
        }
    }

    public static final void run$10(AActionS573S0100000_7 aActionS573S0100000_7) {
        ((Function0) aActionS573S0100000_7.l0).invoke();
    }

    public static final void run$11(AActionS573S0100000_7 aActionS573S0100000_7) {
        ((Function0) aActionS573S0100000_7.l0).invoke();
    }

    public static final void run$9(AActionS573S0100000_7 aActionS573S0100000_7) {
        ((Function0) aActionS573S0100000_7.l0).invoke();
    }

    public static final void run$0(AActionS573S0100000_7 aActionS573S0100000_7) {
        ((CommentQuestionnaireLayout) aActionS573S0100000_7.l0).setVisibility(0);
    }

    public static final void run$2(AActionS573S0100000_7 aActionS573S0100000_7) {
        ((TextView) aActionS573S0100000_7.l0).setVisibility(8);
    }

    public static final void run$5(AActionS573S0100000_7 aActionS573S0100000_7) {
        ((SelfSubmitFunction) aActionS573S0100000_7.l0).LJ.s = true;
    }

    public static final void run$6(AActionS573S0100000_7 aActionS573S0100000_7) {
        ((OrderBottomBarHandler) aActionS573S0100000_7.l0).getClass();
        ((OrderBottomBarHandler) aActionS573S0100000_7.l0).LIZ(true);
    }

    public static final void run$8(AActionS573S0100000_7 aActionS573S0100000_7) {
        ((OrderSearchResultActivity) aActionS573S0100000_7.l0).h4().LJ();
    }

    public static final void run$4(AActionS573S0100000_7 aActionS573S0100000_7) {
        BuyNowLog.LIZLLL("selfDelay", "selfDelay finishes");
        ((Function1) aActionS573S0100000_7.l0).invoke(C0E67.LIZJ(false, null, null, 7));
    }

    public static final void run$12(AActionS573S0100000_7 aActionS573S0100000_7) {
        Integer numValueOf;
        SkuParams skuParams;
        EventActionImpl eventActionImpl = new EventActionImpl();
        UltimateBuyParams ultimateBuyParams = (UltimateBuyParams) aActionS573S0100000_7.l0;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("page_scene", ProfileManager.VERSION);
        if (ultimateBuyParams != null && (skuParams = ultimateBuyParams.getSkuParams()) != null) {
            numValueOf = Integer.valueOf(skuParams.getSceneType());
        } else {
            numValueOf = null;
        }
        pairArr[1] = TuplesKt.to("scene_type", String.valueOf(C337620D5h.LJI(numValueOf)));
        eventActionImpl.LIZJ("enter_submit_orders", MapsKt__MapsKt.mapOf(pairArr));
    }

    public static final void run$7(AActionS573S0100000_7 aActionS573S0100000_7) {
        List<SingleOrderListCache> arrayList;
        OrderCacheManager orderCacheManager = ((OrderListRequestViewModel) aActionS573S0100000_7.l0).g;
        if (orderCacheManager != null && BusinessSample.LJIILL() && !orderCacheManager.LJII.get()) {
            Context context = orderCacheManager.LIZ;
            String strLIZ = null;
            if (context != null) {
                strLIZ = C362870E4k.LIZ(context, "IESECOrderListCacheKey");
            }
            Object objFromJson = GsonProtectorUtils.fromJson(GsonUtil.LIZ(), strLIZ, orderCacheManager.LJI);
            if (!TypeIntrinsics.isMutableList(objFromJson) || (arrayList = (List) objFromJson) == null) {
                arrayList = new ArrayList<>();
            }
            orderCacheManager.LJ = arrayList;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
            for (Object obj : arrayList) {
                linkedHashMap.put(((SingleOrderListCache) obj).getCacheKey(), obj);
            }
            orderCacheManager.LJFF = linkedHashMap;
            orderCacheManager.LJII.compareAndSet(false, true);
        }
    }

    public static final void run$1(AActionS573S0100000_7 aActionS573S0100000_7) throws JSONException {
        String creativeId;
        String logExtra;
        String adExtraData;
        ECAdLogExtra adLogExtra;
        long jLongValue;
        OpenThirdPlatformUtil.LIZ.getClass();
        ShoppingOpenAppBackLogWatcher shoppingOpenAppBackLogWatcher = ShoppingOpenAppBackLogWatcher.LIZ;
        shoppingOpenAppBackLogWatcher.getClass();
        if (!ShoppingOpenAppBackLogWatcher.LIZLLL) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            shoppingOpenAppBackLogWatcher.getClass();
            if (jCurrentTimeMillis - ShoppingOpenAppBackLogWatcher.LIZJ >= 5000) {
                return;
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        TrackParam trackParam = (TrackParam) aActionS573S0100000_7.l0;
        OpenAppBackLogParams openAppBackLogParams = null;
        String groupId = null;
        if (trackParam != null && (adLogExtra = trackParam.getAdLogExtra()) != null) {
            C0DCU c0dcu = C0DCU.LIZ;
            String creativeId2 = adLogExtra.getCreativeId();
            creativeId2.toString();
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(adLogExtra.getGroupId());
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            String logExtra2 = adLogExtra.getLogExtra();
            String adExtraData2 = adLogExtra.getAdExtraData();
            Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("local_time_ms", Long.valueOf(jCurrentTimeMillis2)));
            c0dcu.getClass();
            JSONObject jSONObjectLIZIZ = C0DCU.LIZIZ(null, logExtra2, C0DCU.LIZ(adExtraData2, mapMapOf), null);
            jSONObjectLIZIZ.put("refer", "button");
            C0DCU.LJ(jLongValue, "shop_deeplink_success", creativeId2, jSONObjectLIZIZ);
        }
        TrackParam trackParam2 = (TrackParam) aActionS573S0100000_7.l0;
        if (trackParam2 != null) {
            ECAdLogExtra adLogExtra2 = trackParam2.getAdLogExtra();
            if (adLogExtra2 != null) {
                creativeId = adLogExtra2.getCreativeId();
            } else {
                creativeId = null;
            }
            String strValueOf = String.valueOf(creativeId);
            ECAdLogExtra adLogExtra3 = trackParam2.getAdLogExtra();
            if (adLogExtra3 != null) {
                logExtra = adLogExtra3.getLogExtra();
            } else {
                logExtra = null;
            }
            ECAdLogExtra adLogExtra4 = trackParam2.getAdLogExtra();
            if (adLogExtra4 != null) {
                adExtraData = adLogExtra4.getAdExtraData();
            } else {
                adExtraData = null;
            }
            ECAdLogExtra adLogExtra5 = trackParam2.getAdLogExtra();
            if (adLogExtra5 != null) {
                groupId = adLogExtra5.getGroupId();
            }
            openAppBackLogParams = openAppBackLogParams;
            OpenAppBackLogParams openAppBackLogParams2 = new OpenAppBackLogParams(jCurrentTimeMillis2, strValueOf, logExtra, adExtraData, groupId, trackParam2.getSourcePage(), trackParam2.getAuthorId(), trackParam2.getGroupId(), trackParam2.getCommodityId(), trackParam2.getProductId(), trackParam2.getCommodityType());
        }
        shoppingOpenAppBackLogWatcher.getClass();
        if (!ShoppingOpenAppBackLogWatcher.LIZLLL) {
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            shoppingOpenAppBackLogWatcher.getClass();
            if (jCurrentTimeMillis3 - ShoppingOpenAppBackLogWatcher.LIZJ < 5000) {
                ShoppingOpenAppBackLogWatcher.LIZIZ(openAppBackLogParams);
                return;
            }
        }
        ShoppingOpenAppBackLogWatcher.LIZJ(GsonProtectorUtils.toJson(new Gson(), openAppBackLogParams));
    }

    public static final void run$3(AActionS573S0100000_7 aActionS573S0100000_7) {
        Map<String, String> allQueryParams;
        BuyNowFragment buyNowFragment = (BuyNowFragment) aActionS573S0100000_7.l0;
        try {
            Context context = buyNowFragment.getContext();
            Object objLIZ = null;
            if (context != null) {
                IMonitorService iMonitorService = (IMonitorService) ECSdk.INSTANCE.getService(IMonitorService.class);
                if (iMonitorService != null) {
                    JSONObject jSONObject = new JSONObject();
                    IBuyNowQuery iBuyNowQuery = buyNowFragment.xV().a.LIZ;
                    if (iBuyNowQuery != null) {
                        allQueryParams = iBuyNowQuery.getAllQueryParams();
                    } else {
                        allQueryParams = null;
                    }
                    jSONObject.put("schema_query_items", C337620D5h.LJIJJ(allQueryParams));
                    IBuyNowQuery iBuyNowQuery2 = buyNowFragment.xV().a.LIZ;
                    if (iBuyNowQuery2 != null) {
                        objLIZ = iBuyNowQuery2.getMegaObjectJsonString();
                    }
                    jSONObject.put("mega_object", objLIZ);
                    jSONObject.put("tech_type", "android");
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    IMonitorService.DefaultImpls.monitor$default(iMonitorService, context, "buynow_yata_check", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().LIZ(), 8, null);
                }
                objLIZ = C350840DiR.LIZ(context);
            }
            Result.m1866constructorimpl(objLIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.buy.con.BuyNowFragment$checkSchema$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public AActionS573S0100000_7(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
