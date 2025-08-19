package X;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.poi.IPoiSearchService;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.services.PoiSearchService;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.utils.AnchorUpdater;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.16Ie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20793316Ie {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final ExtensionMisc extensionMisc, Activity activity, final AVPublishContentType contentType, String str) {
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        IPoiSearchService iPoiSearchServiceLJII = PoiSearchService.LJII();
        if (iPoiSearchServiceLJII != null) {
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(extensionMisc.getCandidateLog())) {
                bundle.putString("candidateloc", extensionMisc.getCandidateLog());
            }
            bundle.putBoolean("enable_global_search", false);
            bundle.putBoolean("is_over_sea", false);
            if (str == null) {
                str = "";
            }
            bundle.putString("creation_id", str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(iPoiSearchServiceLJII.LIZ(activity, bundle, new C160X() { // from class: X.16Id
                @Override // X.C160X
                public final void LIZ(IPoiSearchService.ResultType resultType, PoiStruct poiStruct, String str2, int i) {
                    String str3;
                    String poiId;
                    PoiStruct poiStruct2;
                    String str4;
                    String str5;
                    String strLJLL = PoiServiceImpl.LLJJJJLIIL().LJLL("keyword", poiStruct);
                    String str6 = "";
                    if (strLJLL == null) {
                        strLJLL = "";
                    }
                    if (TextUtils.isEmpty(strLJLL)) {
                        str3 = "default_search_poi";
                    } else {
                        str3 = "search_poi";
                    }
                    String str7 = null;
                    if (poiStruct != null) {
                        poiId = poiStruct.getPoiId();
                    } else {
                        poiId = null;
                    }
                    if (StringsKt__StringsJVMKt.equals("NULL", poiId, true)) {
                        poiStruct2 = null;
                    } else {
                        poiStruct2 = poiStruct;
                    }
                    AnchorUpdater updateAnchor = extensionMisc.getExtensionDataRepo().getUpdateAnchor();
                    Gson gson = new Gson();
                    Pair[] pairArr = new Pair[2];
                    if (poiStruct2 != null) {
                        str4 = poiStruct2.poiId;
                    } else {
                        str4 = null;
                    }
                    pairArr[0] = TuplesKt.to("poi_id", str4);
                    if (poiStruct2 != null) {
                        str7 = poiStruct2.poiName;
                    }
                    pairArr[1] = TuplesKt.to("poi_name", str7);
                    String json = GsonProtectorUtils.toJson(gson, MapsKt__MapsKt.mapOf(pairArr));
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    if (poiStruct2 == null || (str5 = poiStruct2.poiName) == null) {
                        str5 = "";
                    }
                    updateAnchor.setValue(new AnchorTransData("user_click", 2, json, str5, "", 1, "", null, null));
                    String strLJLL2 = PoiServiceImpl.LLJJJJLIIL().LJLL("order", poiStruct);
                    if (strLJLL2 == null) {
                        strLJLL2 = "";
                    }
                    if (TextUtils.isEmpty(strLJLL2)) {
                        strLJLL2 = GeckoXAdapter.INVALID_BUCKET_ID;
                    }
                    String strLJLL3 = PoiServiceImpl.LLJJJJLIIL().LJLL("logpb", poiStruct);
                    if (strLJLL3 != null) {
                        str6 = strLJLL3;
                    }
                    Intrinsics.checkNotNull(str2);
                    Intrinsics.checkNotNull(poiStruct);
                    AVPublishContentType aVPublishContentType = contentType;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "edit_page");
                    eventMapBuilderNewBuilder.appendParam("poi_type", String.valueOf(poiStruct.iconType));
                    eventMapBuilderNewBuilder.appendParam("poi_id", poiStruct.poiId);
                    eventMapBuilderNewBuilder.appendParam("enter_method", str3);
                    eventMapBuilderNewBuilder.appendParam("content_type", aVPublishContentType);
                    eventMapBuilderNewBuilder.appendParam("log_pb", str6);
                    eventMapBuilderNewBuilder.appendParam("order", strLJLL2);
                    eventMapBuilderNewBuilder.appendParam("key_word", strLJLL);
                    eventMapBuilderNewBuilder.appendParam("is_media_location", poiStruct.isCandidate());
                    eventMapBuilderNewBuilder.appendParam("distance_info", poiStruct.getDistance());
                    eventMapBuilderNewBuilder.appendParam("search_region_type", str2);
                    PoiMobServiceImpl.LJJIJIL().LJIILIIL(poiStruct, "choose_poi", eventMapBuilderNewBuilder);
                }
            }));
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("add_poi");
            mobClickObtain.setLabelName("edit_page");
            MobClickHelper.onEvent(mobClickObtain);
        }
    }
}
