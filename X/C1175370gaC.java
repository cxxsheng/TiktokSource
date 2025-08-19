package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.discover.absettings.ECSearchEnableFixDefaultLandingTabSettings;
import com.ss.android.ugc.aweme.discover.commodity.helper.CommodityHasMoreTabHelper;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.common.activity.ECSearchActivity;
import com.ss.android.ugc.aweme.search.common.activity.ECSearchStubActivity;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.mob.SearchSchemaMonitorEvent;
import com.ss.android.ugc.aweme.search.common.result.sug.viewholder.slice.init.EcomSearchSliceHelper;
import com.ss.android.ugc.aweme.search.common.result.sug.viewholder.slice.settings.EcSearchSliceSugAb;
import com.ss.android.ugc.aweme.search.common.settings.EcSearchEnterFromSettings;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTool;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTrigger;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffCenter;
import com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffManager;
import com.ss.android.ugc.aweme.search.model.SearchConfig;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.settings.newdesgin.SearchNewDesignEraAB;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0gaC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175370gaC {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf("ecom_search_order_center_inout_both_same_style_search");

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZ(Uri routeUri, ECSearchParam.Builder searchParamBuilder) {
        Object objCreateFailure;
        JSONObject jSONObject;
        String strOptString;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(routeUri, "routeUri");
        Intrinsics.checkNotNullParameter(searchParamBuilder, "searchParamBuilder");
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        String adId = ecommerceServiceLIZIZ != null ? ecommerceServiceLIZIZ.getAdId() : null;
        EcommerceService ecommerceServiceLIZIZ2 = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ2 != null) {
            ecommerceServiceLIZIZ2.setAdId(null);
        }
        Set<String> queryParameterNames = routeUri.getQueryParameterNames();
        if (queryParameterNames == null || queryParameterNames.isEmpty()) {
            return;
        }
        for (String str : queryParameterNames) {
            if (str != null) {
                switch (str.hashCode()) {
                    case -2135058808:
                        if (str.equals("search_passthrough_params")) {
                            String queryParameter = routeUri.getQueryParameter(str);
                            if (queryParameter != null) {
                                searchParamBuilder.setPassThroughParams(queryParameter);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -2130235764:
                        if (str.equals("entrance_tab")) {
                            String queryParameter2 = routeUri.getQueryParameter(str);
                            if (queryParameter2 != null) {
                                searchParamBuilder.setEntranceTab(queryParameter2);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -2051025175:
                        if (str.equals("show_keyboard")) {
                            String queryParameter3 = routeUri.getQueryParameter(str);
                            if (queryParameter3 != null) {
                                try {
                                    searchParamBuilder.setShowKeyboard(Integer.parseInt(queryParameter3));
                                    break;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.im.ecs3", "buseap", "java/lang/Exception", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(e, "saas_search_parse_schema");
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -2013051485:
                        if (str.equals("last_scene")) {
                            String queryParameter4 = routeUri.getQueryParameter(str);
                            if (queryParameter4 != null) {
                                searchParamBuilder.setLastScene(queryParameter4);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1947702144:
                        if (str.equals("non_full_config")) {
                            String queryParameter5 = routeUri.getQueryParameter(str);
                            if (queryParameter5 != null) {
                                searchParamBuilder.setNonFullConfig(queryParameter5);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1936786367:
                        if (str.equals("sug_hint")) {
                            String queryParameter6 = routeUri.getQueryParameter(str);
                            if (queryParameter6 != null) {
                                searchParamBuilder.setSugHint(queryParameter6);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1901827785:
                        if (str.equals("show_content")) {
                            String queryParameter7 = routeUri.getQueryParameter(str);
                            if (queryParameter7 != null) {
                                searchParamBuilder.setShowContent(queryParameter7);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1773577784:
                        if (str.equals("hide_sug")) {
                            String queryParameter8 = routeUri.getQueryParameter(str);
                            if (queryParameter8 == null) {
                                break;
                            } else if (StringsKt__StringsJVMKt.equals(queryParameter8, "true", true)) {
                                searchParamBuilder.setHideSug(1);
                                break;
                            } else if (StringsKt__StringsJVMKt.equals(queryParameter8, "false", true)) {
                                searchParamBuilder.setHideSug(0);
                                break;
                            } else {
                                searchParamBuilder.setHideSug(Integer.parseInt(queryParameter8));
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1696874790:
                        if (str.equals("trending_words_from")) {
                            String queryParameter9 = routeUri.getQueryParameter(str);
                            if (queryParameter9 != null) {
                                searchParamBuilder.setTrendingWordsFrom(queryParameter9);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1572211365:
                        if (str.equals("need_send_close_extra")) {
                            String queryParameter10 = routeUri.getQueryParameter(str);
                            if (queryParameter10 != null) {
                                searchParamBuilder.setNeedSendCloseExtra(queryParameter10);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1570056317:
                        if (str.equals("video_info_extra")) {
                            String queryParameter11 = routeUri.getQueryParameter(str);
                            if (queryParameter11 != null) {
                                searchParamBuilder.setVideoInfoExtra(queryParameter11);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1512022125:
                        if (str.equals("aweme_id")) {
                            String queryParameter12 = routeUri.getQueryParameter(str);
                            if (queryParameter12 != null) {
                                searchParamBuilder.setAwemeId(queryParameter12);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1501985745:
                        if (str.equals("enter_from_method")) {
                            String queryParameter13 = routeUri.getQueryParameter(str);
                            if (queryParameter13 != null) {
                                searchParamBuilder.setEnterFromMethod(queryParameter13);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1390435021:
                        if (str.equals("icon_text")) {
                            String queryParameter14 = routeUri.getQueryParameter(str);
                            if (queryParameter14 != null) {
                                searchParamBuilder.setHintIconText(queryParameter14);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1330710590:
                        if (str.equals("enter_from_second")) {
                            String queryParameter15 = routeUri.getQueryParameter(str);
                            if (queryParameter15 != null) {
                                searchParamBuilder.setEnterFromSecond(queryParameter15);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1298782681:
                        if (str.equals("keywordList")) {
                            String queryParameter16 = routeUri.getQueryParameter(str);
                            if (queryParameter16 != null) {
                                try {
                                    Type type = new TypeToken<List<? extends String>>() { // from class: X.088r
                                    }.getType();
                                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                                    List<String> list = (List) C898070Z4w.LIZ.fromJson(queryParameter16, type);
                                    Intrinsics.checkNotNull(list);
                                    searchParamBuilder.setKeywordList(list);
                                    objCreateFailure2 = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure2);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.im.ecs3", "buseap", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure2 = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure2);
                                }
                                Result.m1865boximpl(objCreateFailure2);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1272274258:
                        if (str.equals("picture_url")) {
                            String queryParameter17 = routeUri.getQueryParameter(str);
                            if (queryParameter17 != null) {
                                searchParamBuilder.setPictureUrl(queryParameter17);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1244335699:
                        if (str.equals("from_gid")) {
                            String queryParameter18 = routeUri.getQueryParameter(str);
                            if (queryParameter18 != null) {
                                searchParamBuilder.setFromGid(queryParameter18);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1160605116:
                        if (str.equals("hide_keyboard")) {
                            String queryParameter19 = routeUri.getQueryParameter(str);
                            if (queryParameter19 != null) {
                                searchParamBuilder.setShowKeyboard(Integer.parseInt(queryParameter19) ^ 1);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1147692044:
                        if (str.equals("address")) {
                            String queryParameter20 = routeUri.getQueryParameter(str);
                            if (queryParameter20 != null) {
                                searchParamBuilder.setEcomMarketAddress(queryParameter20);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1101383022:
                        if (str.equals("need_send_close_message")) {
                            String queryParameter21 = routeUri.getQueryParameter(str);
                            if (queryParameter21 != null) {
                                searchParamBuilder.setNeedSendCloseMessage(Intrinsics.areEqual(ProfileManager.VERSION, queryParameter21));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1076964254:
                        if (str.equals("enter_group_id")) {
                            String queryParameter22 = routeUri.getQueryParameter(str);
                            if (queryParameter22 != null) {
                                searchParamBuilder.setEnterGroupId(queryParameter22);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1046993439:
                        if (str.equals("sec_author_id")) {
                            String queryParameter23 = routeUri.getQueryParameter(str);
                            if (queryParameter23 != null) {
                                searchParamBuilder.setSecAuthorId(queryParameter23);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -992137736:
                        if (str.equals("should_shield_commodity_toolbar_function")) {
                            break;
                        } else {
                            break;
                        }
                    case -934964668:
                        if (str.equals(MiPushCommandMessage.KEY_REASON)) {
                            String queryParameter24 = routeUri.getQueryParameter(str);
                            if (queryParameter24 != null) {
                                searchParamBuilder.setReason(queryParameter24);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -818786127:
                        if (str.equals("enter_from")) {
                            String queryParameter25 = routeUri.getQueryParameter(str);
                            if (queryParameter25 != null) {
                                searchParamBuilder.setEnterFrom(queryParameter25);
                            }
                            String strLIZ = EcSearchEnterFromSettings.LIZ(searchParamBuilder.getEnterFrom());
                            if (strLIZ != null) {
                                searchParamBuilder.setEnterFrom(strLIZ);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -814408215:
                        if (str.equals("keyword")) {
                            String queryParameter26 = routeUri.getQueryParameter(str);
                            if (queryParameter26 != null) {
                                searchParamBuilder.setKeyword(queryParameter26);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -763807553:
                        if (str.equals("tag_type")) {
                            String queryParameter27 = routeUri.getQueryParameter(str);
                            if (queryParameter27 != null) {
                                searchParamBuilder.setHintIconTagType(queryParameter27);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -685906904:
                        if (str.equals("enter_method")) {
                            String queryParameter28 = routeUri.getQueryParameter(str);
                            if (queryParameter28 != null) {
                                searchParamBuilder.setEnterMethod(queryParameter28);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -657183940:
                        if (str.equals("should_keep_one_commodity_tab")) {
                            String queryParameter29 = routeUri.getQueryParameter(str);
                            if (queryParameter29 != null) {
                                searchParamBuilder.setShouldKeepOneCommodityTab(Integer.valueOf(Integer.parseInt(queryParameter29)));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -539642911:
                        if (str.equals("search_from")) {
                            String queryParameter30 = routeUri.getQueryParameter(str);
                            if (queryParameter30 != null) {
                                searchParamBuilder.setSearchFrom(queryParameter30);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -329995663:
                        if (str.equals("words_source")) {
                            String queryParameter31 = routeUri.getQueryParameter(str);
                            if (queryParameter31 != null) {
                                searchParamBuilder.setWordSource(queryParameter31);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -297525420:
                        if (str.equals("is_search_button")) {
                            String queryParameter32 = routeUri.getQueryParameter(str);
                            if (queryParameter32 != null) {
                                try {
                                    searchParamBuilder.setSearchButton(Integer.parseInt(queryParameter32));
                                    break;
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.im.ecs3", "buseap", "java/lang/Exception", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(e2, "saas_search_parse_schema");
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -266558761:
                        if (str.equals("previous_page")) {
                            String queryParameter33 = routeUri.getQueryParameter(str);
                            if (queryParameter33 != null) {
                                searchParamBuilder.setPreviousPage(queryParameter33);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -196353205:
                        if (str.equals("show_sug_page")) {
                            String queryParameter34 = routeUri.getQueryParameter(str);
                            if (queryParameter34 != null) {
                                searchParamBuilder.setShowSugPage(Intrinsics.areEqual(ProfileManager.VERSION, queryParameter34));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -190092677:
                        if (str.equals("base_keyword")) {
                            String queryParameter35 = routeUri.getQueryParameter(str);
                            if (queryParameter35 != null) {
                                searchParamBuilder.setBaseKeyword(queryParameter35);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -46719451:
                        if (str.equals("mall_extra")) {
                            String queryParameter36 = routeUri.getQueryParameter(str);
                            if (queryParameter36 != null) {
                                searchParamBuilder.setMallExtra(queryParameter36);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 3575610:
                        if (str.equals("type")) {
                            String queryParameter37 = routeUri.getQueryParameter(str);
                            if (queryParameter37 != null) {
                                searchParamBuilder.setTargetTabName(queryParameter37);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 64698861:
                        if (str.equals("middleInfoExtra")) {
                            String queryParameter38 = routeUri.getQueryParameter(str);
                            if (queryParameter38 != null) {
                                searchParamBuilder.setMiddlePageParams(queryParameter38);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 86846870:
                        if (str.equals("sug_extra")) {
                            String queryParameter39 = routeUri.getQueryParameter(str);
                            if (queryParameter39 != null) {
                                searchParamBuilder.setSugExtra(queryParameter39);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 96965648:
                        if (str.equals(MiPushMessage.KEY_EXTRA)) {
                            String queryParameter40 = routeUri.getQueryParameter(str);
                            if (queryParameter40 == null) {
                                break;
                            } else {
                                if (adId != null) {
                                    try {
                                        if (adId.length() != 0 && queryParameter40.length() > 0 && (strOptString = (jSONObject = new JSONObject(queryParameter40)).optString("log_info")) != null && strOptString.length() != 0) {
                                            JSONObject jSONObject2 = new JSONObject(strOptString);
                                            jSONObject2.putOpt("ecom_search_ad_id", adId);
                                            jSONObject.putOpt("log_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                            queryParameter40 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                        }
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.com.im.ecs3", "buseap", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                                searchParamBuilder.setExtra(queryParameter40);
                                break;
                            }
                        } else {
                            continue;
                        }
                        break;
                    case 139937063:
                        if (str.equals("tag_icon_trans")) {
                            String queryParameter41 = routeUri.getQueryParameter(str);
                            if (queryParameter41 != null) {
                                searchParamBuilder.setSearchHintIcon(queryParameter41);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 166131389:
                        if (str.equals("group_result_id")) {
                            String queryParameter42 = routeUri.getQueryParameter(str);
                            if (queryParameter42 != null) {
                                searchParamBuilder.setGroupResultId(queryParameter42);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 191213151:
                        if (str.equals("search_entrance_style")) {
                            String queryParameter43 = routeUri.getQueryParameter(str);
                            if (queryParameter43 != null) {
                                searchParamBuilder.setSearchEntranceStyle(queryParameter43);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 248581099:
                        if (str.equals("search_hint_word")) {
                            String queryParameter44 = routeUri.getQueryParameter(str);
                            if (queryParameter44 != null) {
                                searchParamBuilder.setSearchHint(queryParameter44);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 271909869:
                        if (str.equals("should_hide_toolbar_function")) {
                            break;
                        } else {
                            break;
                        }
                    case 338406772:
                        if (str.equals("promotion_extra")) {
                            String queryParameter45 = routeUri.getQueryParameter(str);
                            if (queryParameter45 != null) {
                                searchParamBuilder.setPromotionExtra(queryParameter45);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 385931614:
                        if (str.equals("feed_play_duration")) {
                            String queryParameter46 = routeUri.getQueryParameter(str);
                            if (queryParameter46 != null) {
                                searchParamBuilder.setFeedPlayDuration(Long.parseLong(queryParameter46));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 463013978:
                        if (str.equals("search_style")) {
                            String queryParameter47 = routeUri.getQueryParameter(str);
                            if (queryParameter47 != null) {
                                searchParamBuilder.setSearchStyle(queryParameter47);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 495151089:
                        if (str.equals("source_btm_token")) {
                            String queryParameter48 = routeUri.getQueryParameter(str);
                            if (queryParameter48 != null) {
                                searchParamBuilder.setSourceBtmToken(queryParameter48);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 499389714:
                        if (str.equals("gd_label")) {
                            String queryParameter49 = routeUri.getQueryParameter(str);
                            if (queryParameter49 != null) {
                                searchParamBuilder.setGdLabel(queryParameter49);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 506361563:
                        if (str.equals("group_id")) {
                            String queryParameter50 = routeUri.getQueryParameter(str);
                            if (queryParameter50 != null) {
                                searchParamBuilder.setGroupId(queryParameter50);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 532906889:
                        if (str.equals("pendant_params")) {
                            String queryParameter51 = routeUri.getQueryParameter(str);
                            if (queryParameter51 != null) {
                                try {
                                    searchParamBuilder.setPendantParams((Map) GsonUtil.getGson().fromJson(queryParameter51, (Type) Map.class));
                                    break;
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.com.im.ecs3", "buseap", "java/lang/Exception", ProfileManager.VERSION);
                                    e3.toString();
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 700130234:
                        if (str.equals("extraLogParams")) {
                            String queryParameter52 = routeUri.getQueryParameter(str);
                            if (queryParameter52 != null) {
                                try {
                                    String strOptString2 = new JSONObject(queryParameter52).optString("word_reason");
                                    if (strOptString2 == null) {
                                        strOptString2 = "";
                                    }
                                    searchParamBuilder.setWordReason(strOptString2);
                                    objCreateFailure = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.sea.com.im.ecs3", "buseap", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th3);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Result.m1865boximpl(objCreateFailure);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 726831056:
                        if (str.equals("from_group_id")) {
                            String queryParameter53 = routeUri.getQueryParameter(str);
                            if (queryParameter53 != null) {
                                searchParamBuilder.setFromGroupId(queryParameter53);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 858923796:
                        if (str.equals("trans_event_extra")) {
                            String queryParameter54 = routeUri.getQueryParameter(str);
                            if (queryParameter54 != null) {
                                searchParamBuilder.setTransEventExtra(queryParameter54);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 883692091:
                        if (str.equals("page_name")) {
                            String queryParameter55 = routeUri.getQueryParameter(str);
                            if (queryParameter55 != null) {
                                searchParamBuilder.setPageName(queryParameter55);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 883893994:
                        if (str.equals("page_type")) {
                            String queryParameter56 = routeUri.getQueryParameter(str);
                            if (queryParameter56 != null) {
                                searchParamBuilder.setPageType(Integer.parseInt(queryParameter56));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 894001516:
                        if (str.equals("search_channel")) {
                            String queryParameter57 = routeUri.getQueryParameter(str);
                            if (queryParameter57 != null) {
                                searchParamBuilder.setSearchChannel(queryParameter57);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 955996655:
                        if (str.equals("search_hint_word_id")) {
                            String queryParameter58 = routeUri.getQueryParameter(str);
                            if (queryParameter58 != null) {
                                searchParamBuilder.setSearchHintWordId(queryParameter58);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1005514169:
                        if (str.equals("search_config")) {
                            String queryParameter59 = routeUri.getQueryParameter(str);
                            if (queryParameter59 != null) {
                                try {
                                    searchParamBuilder.setSearchConfig((SearchConfig) GsonUtil.fromJson(queryParameter59, SearchConfig.class));
                                    break;
                                } catch (Exception e4) {
                                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sea.com.im.ecs3", "buseap", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("resolve SearchConfig failed: ");
                                    sb.append(e4);
                                    StringBuilderCache.release(sb);
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1018731210:
                        if (str.equals("search_hint_word_log_id")) {
                            String queryParameter60 = routeUri.getQueryParameter(str);
                            if (queryParameter60 != null) {
                                searchParamBuilder.setSearchHintWordLogId(queryParameter60);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1216475079:
                        if (str.equals("client_engine_extra")) {
                            String queryParameter61 = routeUri.getQueryParameter(str);
                            if (queryParameter61 != null) {
                                searchParamBuilder.setClientEngineExtra(queryParameter61);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1299729785:
                        if (str.equals("enable_pull_to_full_page")) {
                            searchParamBuilder.setEnablePullToFullPage(routeUri.getBooleanQueryParameter(str, false));
                            break;
                        } else {
                            continue;
                        }
                    case 1379892991:
                        if (str.equals("room_id")) {
                            String queryParameter62 = routeUri.getQueryParameter(str);
                            if (queryParameter62 != null) {
                                searchParamBuilder.setRoomId(queryParameter62);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1416723757:
                        if (str.equals("video_ph_word")) {
                            String queryParameter63 = routeUri.getQueryParameter(str);
                            if (queryParameter63 != null) {
                                searchParamBuilder.setVideoPhWord(queryParameter63);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1463800466:
                        if (str.equals("search_source")) {
                            String queryParameter64 = routeUri.getQueryParameter(str);
                            if (queryParameter64 != null) {
                                searchParamBuilder.setSearchSource(queryParameter64);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1475600463:
                        if (str.equals("author_id")) {
                            String queryParameter65 = routeUri.getQueryParameter(str);
                            if (queryParameter65 != null) {
                                searchParamBuilder.setAuthorId(queryParameter65);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1477847209:
                        if (str.equals("common_search_params")) {
                            String queryParameter66 = routeUri.getQueryParameter(str);
                            if (queryParameter66 != null) {
                                searchParamBuilder.setCommonSearchInfo(queryParameter66);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1610110710:
                        if (str.equals("mob_params_extra")) {
                            String queryParameter67 = routeUri.getQueryParameter(str);
                            if (queryParameter67 == null) {
                                break;
                            } else {
                                if (adId != null) {
                                    try {
                                        if (adId.length() != 0 && queryParameter67.length() > 0) {
                                            JSONObject jSONObject3 = new JSONObject(queryParameter67);
                                            jSONObject3.putOpt("ecom_search_ad_id", adId);
                                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                                            queryParameter67 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
                                        }
                                    } catch (Throwable th4) {
                                        CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.sea.com.im.ecs3", "buseap", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                                searchParamBuilder.setMobParamsExtra(queryParameter67);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1614915556:
                        if (str.equals("display_hint")) {
                            String queryParameter68 = routeUri.getQueryParameter(str);
                            if (queryParameter68 != null) {
                                searchParamBuilder.setDisplayHint(queryParameter68);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1631163343:
                        if (str.equals("pass_through_marketing_info")) {
                            String queryParameter69 = routeUri.getQueryParameter(str);
                            if (queryParameter69 != null) {
                                searchParamBuilder.setPassThroughMarketingInfo(queryParameter69);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1642811807:
                        if (str.equals("is_hit_ab_page_animation_crowd")) {
                            String queryParameter70 = routeUri.getQueryParameter(str);
                            if (queryParameter70 != null) {
                                searchParamBuilder.setHitABPageAnimationCrowd(Intrinsics.areEqual(queryParameter70, "true"));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1736160442:
                        if (str.equals("show_content_gid")) {
                            String queryParameter71 = routeUri.getQueryParameter(str);
                            if (queryParameter71 != null) {
                                searchParamBuilder.setShowContentGid(queryParameter71);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1781166887:
                        if (str.equals("recommend_reason")) {
                            String queryParameter72 = routeUri.getQueryParameter(str);
                            if (queryParameter72 != null) {
                                searchParamBuilder.setHintIconRecommendReason(queryParameter72);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1781191808:
                        if (str.equals("video_ph_word_info")) {
                            String queryParameter73 = routeUri.getQueryParameter(str);
                            if (queryParameter73 != null) {
                                searchParamBuilder.setVideoPhWordInfo(queryParameter73);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1786457275:
                        if (str.equals("needBack2Origin")) {
                            String queryParameter74 = routeUri.getQueryParameter(str);
                            if (queryParameter74 != null) {
                                searchParamBuilder.setNeedBack2Origin(Intrinsics.areEqual(ProfileManager.VERSION, queryParameter74));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1819724607:
                        if (str.equals("transition_animation_type")) {
                            String queryParameter75 = routeUri.getQueryParameter(str);
                            if (queryParameter75 != null) {
                                searchParamBuilder.setTransitionAnimationType(Integer.parseInt(queryParameter75));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 2020047791:
                        if (str.equals("float_screen")) {
                            String queryParameter76 = routeUri.getQueryParameter(str);
                            if (queryParameter76 != null) {
                                try {
                                    searchParamBuilder.setFloatScreen(Float.parseFloat(queryParameter76));
                                    break;
                                } catch (Exception e5) {
                                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.sea.com.im.ecs3", "buseap", "java/lang/Exception", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(e5, "saas_search_parse_schema");
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 2041397228:
                        if (str.equals("hide_keyword")) {
                            String queryParameter77 = routeUri.getQueryParameter(str);
                            if (queryParameter77 != null) {
                                searchParamBuilder.setHideKeyboard(Integer.parseInt(queryParameter77));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 2097110929:
                        if (str.equals("ecom_scene_id")) {
                            String queryParameter78 = routeUri.getQueryParameter(str);
                            if (queryParameter78 != null) {
                                searchParamBuilder.setEcomSceneId(queryParameter78);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                }
                String queryParameter79 = routeUri.getQueryParameter(str);
                if (queryParameter79 != null) {
                    searchParamBuilder.setShouldHideToolbarFunction(Integer.parseInt(queryParameter79));
                }
            }
        }
    }

    public static FragmentActivity LIZIZ(ECSearchParam eCSearchParam) {
        try {
            Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
            if (!(activityLIZIZ instanceof FragmentActivity)) {
                return null;
            }
            return (FragmentActivity) activityLIZIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.im.ecs3", "gac", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "saas_search_open_schema_get_activity", MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", eCSearchParam.getEnterFrom()), TuplesKt.to("enter_from_second", eCSearchParam.getEnterFromSecond()), TuplesKt.to("page_type", String.valueOf(eCSearchParam.getPageType()))));
            return null;
        }
    }

    public static void LJI(SearchSchemaMonitorEvent searchSchemaMonitorEvent, ECSearchParam eCSearchParam) {
        String enterFrom;
        String enterFromSecond;
        String enterMethod;
        String enterFromMethod;
        String keyword;
        String string;
        String gdLabel;
        String mallExtra = null;
        if (eCSearchParam == null) {
            enterFrom = null;
        } else {
            try {
                enterFrom = eCSearchParam.getEnterFrom();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.im.ecs3", "mo", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        searchSchemaMonitorEvent.LIZJ("enter_from", enterFrom);
        if (eCSearchParam == null) {
            enterFromSecond = null;
        } else {
            enterFromSecond = eCSearchParam.getEnterFromSecond();
        }
        searchSchemaMonitorEvent.LIZJ("enter_from_second", enterFromSecond);
        if (eCSearchParam == null) {
            enterMethod = null;
        } else {
            enterMethod = eCSearchParam.getEnterMethod();
        }
        searchSchemaMonitorEvent.LIZJ("enter_method", enterMethod);
        if (eCSearchParam == null) {
            enterFromMethod = null;
        } else {
            enterFromMethod = eCSearchParam.getEnterFromMethod();
        }
        searchSchemaMonitorEvent.LIZJ("enter_from_method", enterFromMethod);
        if (eCSearchParam == null) {
            keyword = null;
        } else {
            keyword = eCSearchParam.getKeyword();
        }
        searchSchemaMonitorEvent.LIZJ("search_keyword", keyword);
        if (eCSearchParam == null) {
            string = null;
        } else {
            string = Integer.valueOf(eCSearchParam.getPageType()).toString();
        }
        searchSchemaMonitorEvent.LIZJ("page_type", string);
        if (eCSearchParam == null) {
            gdLabel = null;
        } else {
            gdLabel = eCSearchParam.getGdLabel();
        }
        searchSchemaMonitorEvent.LIZJ("gd_label", gdLabel);
        if (eCSearchParam != null) {
            mallExtra = eCSearchParam.getMallExtra();
        }
        searchSchemaMonitorEvent.LJFF = mallExtra;
        searchSchemaMonitorEvent.LIZJ("is_saas", ProfileManager.VERSION);
        searchSchemaMonitorEvent.LIZJ("EVENT_ORIGIN_FEATURE", "TEMAI");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050 A[Catch: Exception -> 0x00f1, all -> 0x0162, TryCatch #4 {Exception -> 0x00f1, all -> 0x0162, blocks: (B:3:0x0020, B:9:0x0033, B:11:0x0037, B:13:0x0040, B:15:0x0049, B:24:0x006c, B:26:0x007a, B:28:0x0090, B:29:0x0097, B:31:0x009b, B:32:0x00a1, B:34:0x00a5, B:36:0x00ab, B:39:0x00c4, B:41:0x00ca, B:42:0x00e0, B:17:0x0050), top: B:67:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007a A[Catch: Exception -> 0x00f1, all -> 0x0162, TryCatch #4 {Exception -> 0x00f1, all -> 0x0162, blocks: (B:3:0x0020, B:9:0x0033, B:11:0x0037, B:13:0x0040, B:15:0x0049, B:24:0x006c, B:26:0x007a, B:28:0x0090, B:29:0x0097, B:31:0x009b, B:32:0x00a1, B:34:0x00a5, B:36:0x00ab, B:39:0x00c4, B:41:0x00ca, B:42:0x00e0, B:17:0x0050), top: B:67:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e0 A[Catch: Exception -> 0x00f1, all -> 0x0162, TRY_LEAVE, TryCatch #4 {Exception -> 0x00f1, all -> 0x0162, blocks: (B:3:0x0020, B:9:0x0033, B:11:0x0037, B:13:0x0040, B:15:0x0049, B:24:0x006c, B:26:0x007a, B:28:0x0090, B:29:0x0097, B:31:0x009b, B:32:0x00a1, B:34:0x00a5, B:36:0x00ab, B:39:0x00c4, B:41:0x00ca, B:42:0x00e0, B:17:0x0050), top: B:67:0x0020 }] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(android.content.Context r12, com.ss.android.ugc.aweme.search.common.bean.ECSearchParam r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1175370gaC.LJFF(android.content.Context, com.ss.android.ugc.aweme.search.common.bean.ECSearchParam):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent LJII(android.content.Context r12, android.net.Uri r13, boolean r14) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "routeUri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.ss.android.ugc.aweme.discover.commodity.mob.ECSearchSchemaMonitorEvent.LJJIFFI = r13
            Y.ACallableS413S0100000_26 r1 = new Y.ACallableS413S0100000_26
            r0 = 13
            r1.<init>(r13, r12, r0)
            bolts.Task.callInBackground(r1)
            com.ss.android.ugc.aweme.search.common.mob.SearchSchemaMonitorEvent r2 = new com.ss.android.ugc.aweme.search.common.mob.SearchSchemaMonitorEvent
            java.lang.String r0 = "ec_search_schema_parse"
            r2.<init>(r0)
            X.0gaI r3 = new X.0gaI
            r3.<init>()
            r2.LIZJ = r3
            long r0 = java.lang.System.currentTimeMillis()
            r3.LIZ = r0
            com.ss.android.ugc.aweme.search.common.bean.ECSearchParam$Builder r3 = new com.ss.android.ugc.aweme.search.common.bean.ECSearchParam$Builder
            r3.<init>()
            LIZ(r13, r3)
            java.lang.String r0 = r3.getEnterFromSecond()
            r8 = 1
            if (r0 == 0) goto L9e
            int r0 = r0.length()
            if (r0 == 0) goto L9e
            r0 = 0
        L40:
            if (r0 == 0) goto L80
            boolean r0 = com.ss.android.ugc.aweme.settings.ChangeEnterFromSecondToBcmExperiment.isOpen()
            if (r0 == 0) goto L51
            java.lang.String r0 = X.C1211500hWT.LIZ()
            if (r0 == 0) goto L51
            r3.setEnterFromSecond(r0)
        L51:
            com.ss.android.ugc.aweme.search.common.bean.ECSearchParam r4 = r3.build()
            boolean r0 = X.C231100o6.LIZ
            if (r0 == 0) goto L72
            int r1 = r4.getPageType()
            r0 = 2
            if (r1 == r0) goto L6f
            X.0NFx r1 = X.C595180NFx.LIZ
            java.lang.String r0 = r13.toString()
            r1.getClass()
            boolean r0 = X.C595180NFx.LIZJ(r0)
            if (r0 == 0) goto L72
        L6f:
            r4.setFromAlienCard(r8)
        L72:
            LJI(r2, r4)
            java.lang.String r0 = "is_success"
            java.lang.String r5 = "1"
            r2.LIZJ(r0, r5)
            r2.LJ()
            goto La0
        L80:
            boolean r0 = com.ss.android.ugc.aweme.settings.ChangeNonNullFromSecondToBcmExperiment.isOpen()
            if (r0 == 0) goto L51
            java.lang.String r1 = r3.getEnterFrom()
            java.lang.String r0 = r3.getEnterFromSecond()
            boolean r0 = X.C1211500hWT.LIZLLL(r1, r0)
            if (r0 == 0) goto L51
            java.lang.String r0 = X.C1211500hWT.LIZ()
            if (r0 == 0) goto L51
            r3.setEnterFromSecond(r0)
            goto L51
        L9e:
            r0 = 1
            goto L40
        La0:
            java.lang.String r0 = "instant_address"
            java.lang.String r0 = r13.getQueryParameter(r0)     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto Lcb
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lcd
            r7.<init>(r0)     // Catch: java.lang.Throwable -> Lcd
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE     // Catch: java.lang.Throwable -> Lcd
            java.lang.Class<com.bytedance.android.shopping.api.address.IAddressService> r0 = com.bytedance.android.shopping.api.address.IAddressService.class
            java.lang.Object r6 = r1.getService(r0)     // Catch: java.lang.Throwable -> Lcd
            com.bytedance.android.shopping.api.address.IAddressService r6 = (com.bytedance.android.shopping.api.address.IAddressService) r6     // Catch: java.lang.Throwable -> Lcd
            if (r6 == 0) goto Lcb
            r9 = 0
            r10 = 0
            X.0gaJ r11 = new X.0gaJ     // Catch: java.lang.Throwable -> Lcd
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> Lcd
            r11.<init>(r0)     // Catch: java.lang.Throwable -> Lcd
            r6.setAddress(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> Lcd
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lcd
        Lc7:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lcd
            goto Lde
        Lcb:
            r0 = 0
            goto Lc7
        Lcd:
            r3 = move-exception
            java.lang.String r2 = "setInstantAddress"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "c.s.a.u.aw.sea.com.im.ecs3"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r0, r2, r1, r5)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r0)
        Lde:
            android.content.Intent r0 = LIZJ(r12, r4, r8, r14)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1175370gaC.LJII(android.content.Context, android.net.Uri, boolean):android.content.Intent");
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
    public static Intent LJ(Context context, final ECSearchParam eCSearchParam, boolean z, boolean z2) {
        final SearchSchemaMonitorEvent searchSchemaMonitorEvent = new SearchSchemaMonitorEvent("ec_search_schema_open");
        C1175430gaI c1175430gaI = new C1175430gaI();
        searchSchemaMonitorEvent.LIZJ = c1175430gaI;
        c1175430gaI.LIZ = System.currentTimeMillis();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = ProfileManager.VERSION;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        try {
            try {
                if (eCSearchParam.getKeyword() == null) {
                    C1168470gP4 c1168470gP4 = C1168450gP2.LIZ;
                    C1168470gP4 c1168470gP42 = new C1168470gP4();
                    C1168450gP2.LIZ = c1168470gP42;
                    Intrinsics.checkNotNull(c1168470gP42);
                    c1168470gP42.LIZ = System.currentTimeMillis();
                    if (C1168450gP2.LIZIZ == null) {
                        C1168450gP2.LIZIZ = new C1168430gP0();
                    }
                    C1168430gP0 c1168430gP0 = C1168450gP2.LIZIZ;
                    if (c1168430gP0 != null) {
                        c1168430gP0.LJIIJJI = System.currentTimeMillis();
                    }
                }
                Intent intent = new Intent();
                if (z) {
                    intent.setClass(context, ECSearchStubActivity.class);
                } else {
                    intent.setClass(context, ECSearchActivity.class);
                }
                intent.putExtra("search_param", eCSearchParam);
                if (z2) {
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                }
                return intent;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.im.ecs3", "lauac", "java/lang/Exception", ProfileManager.VERSION);
                objectRef.element = "0";
                objectRef2.element = String.valueOf(Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName());
                EnsureManager.ensureNotReachHere(e, "saas_search_open_schema", MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", eCSearchParam.getEnterFrom()), TuplesKt.to("enter_from_second", eCSearchParam.getEnterFromSecond()), TuplesKt.to("page_type", String.valueOf(eCSearchParam.getPageType()))));
                Task.callInBackground(new Callable() { // from class: X.0gaE
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        List<String> list = C1175370gaC.LIZ;
                        SearchSchemaMonitorEvent searchSchemaMonitorEvent2 = searchSchemaMonitorEvent;
                        C1175370gaC.LJI(searchSchemaMonitorEvent2, eCSearchParam);
                        searchSchemaMonitorEvent2.LIZJ("is_success", objectRef.element);
                        searchSchemaMonitorEvent2.LIZJ(MiPushCommandMessage.KEY_REASON, objectRef2.element);
                        searchSchemaMonitorEvent2.LJ();
                        return Unit.INSTANCE;
                    }
                });
                return null;
            }
        } finally {
            Task.callInBackground(new Callable() { // from class: X.0gaE
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    List<String> list = C1175370gaC.LIZ;
                    SearchSchemaMonitorEvent searchSchemaMonitorEvent2 = searchSchemaMonitorEvent;
                    C1175370gaC.LJI(searchSchemaMonitorEvent2, eCSearchParam);
                    searchSchemaMonitorEvent2.LIZJ("is_success", objectRef.element);
                    searchSchemaMonitorEvent2.LIZJ(MiPushCommandMessage.KEY_REASON, objectRef2.element);
                    searchSchemaMonitorEvent2.LJ();
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static Intent LIZJ(Context context, ECSearchParam eCSearchParam, boolean z, boolean z2) {
        String targetTabName;
        String str;
        String targetTabName2;
        String targetTabName3;
        String targetTabName4;
        String targetTabName5;
        String targetTabName6;
        boolean z3;
        IEcMiddlePageBffCenter middlePageBffCenter;
        String targetTabName7;
        SearchEnterParam searchEnterParam;
        String targetTabName8;
        String targetTabName9;
        String targetTabName10;
        SearchResultParam searchResultParam;
        String targetTabName11;
        Intrinsics.checkNotNullParameter(context, "context");
        if (eCSearchParam == null) {
            return null;
        }
        TransmitHandler transmitHandler = ECSearchJatoTool.LIZ;
        ECSearchJatoTool.LIZ(new int[]{2, 8, 1}, 2000L, ECSearchJatoTrigger.SEARCH_PAGE_LAUNCH);
        C0OLW.LIZ();
        HashSet hashSet = new HashSet();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("target tab name = ");
        SearchEnterParam searchEnterParam2 = eCSearchParam.getSearchEnterParam();
        if (searchEnterParam2 != null) {
            targetTabName = searchEnterParam2.getTargetTabName();
        } else {
            targetTabName = null;
        }
        sb.append(targetTabName);
        Logger.d("SearchCommand", StringBuilderCache.release(sb));
        if (CommodityHasMoreTabHelper.saasHasMoreTabs(eCSearchParam.getSearchEnterParam())) {
            SearchEnterParam searchEnterParam3 = eCSearchParam.getSearchEnterParam();
            if (searchEnterParam3 != null) {
                targetTabName8 = searchEnterParam3.getTargetTabName();
            } else {
                targetTabName8 = null;
            }
            C1170250gRw.LIZ = Intrinsics.areEqual(targetTabName8, "ecom_content");
            SearchEnterParam searchEnterParam4 = eCSearchParam.getSearchEnterParam();
            if (searchEnterParam4 != null) {
                targetTabName9 = searchEnterParam4.getTargetTabName();
            } else {
                targetTabName9 = null;
            }
            C1170250gRw.LIZIZ = Intrinsics.areEqual(targetTabName9, "ecom_instant");
            Iterator it = ((ArrayList) new C1170250gRw().LIZ()).iterator();
            str = null;
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                TabFeedModel tabFeedModel = (TabFeedModel) next;
                if (i == 0) {
                    str = tabFeedModel.tabType;
                }
                hashSet.add(tabFeedModel.tabType);
                i = i2;
            }
            SearchEnterParam searchEnterParam5 = eCSearchParam.getSearchEnterParam();
            if (searchEnterParam5 != null) {
                targetTabName10 = searchEnterParam5.getTargetTabName();
            } else {
                targetTabName10 = null;
            }
            if (CollectionsKt___CollectionsKt.contains(hashSet, targetTabName10) && (searchResultParam = eCSearchParam.getSearchResultParam()) != null) {
                SearchEnterParam searchEnterParam6 = eCSearchParam.getSearchEnterParam();
                if (searchEnterParam6 != null) {
                    targetTabName11 = searchEnterParam6.getTargetTabName();
                } else {
                    targetTabName11 = null;
                }
                searchResultParam.targetTab = targetTabName11;
            }
        } else {
            str = "goods";
            if (ECSearchEnableFixDefaultLandingTabSettings.LIZ()) {
                SearchEnterParam searchEnterParam7 = eCSearchParam.getSearchEnterParam();
                if (searchEnterParam7 != null) {
                    targetTabName2 = searchEnterParam7.getTargetTabName();
                } else {
                    targetTabName2 = null;
                }
                C1170240gRv.LIZIZ = targetTabName2;
                SearchEnterParam searchEnterParam8 = eCSearchParam.getSearchEnterParam();
                if (searchEnterParam8 != null && (targetTabName3 = searchEnterParam8.getTargetTabName()) != null) {
                    hashSet.add(targetTabName3);
                }
            } else {
                hashSet.add("goods");
            }
        }
        SearchEnterParam searchEnterParam9 = eCSearchParam.getSearchEnterParam();
        if (searchEnterParam9 != null) {
            targetTabName4 = searchEnterParam9.getTargetTabName();
        } else {
            targetTabName4 = null;
        }
        boolean zContains = CollectionsKt___CollectionsKt.contains(hashSet, targetTabName4);
        String str2 = "";
        if (!zContains && (searchEnterParam = eCSearchParam.getSearchEnterParam()) != null) {
            if (str == null) {
                str = "";
            }
            searchEnterParam.setTargetTabName(str);
        }
        String targetTabName12 = eCSearchParam.getTargetTabName();
        SearchEnterParam searchEnterParam10 = eCSearchParam.getSearchEnterParam();
        if (searchEnterParam10 != null) {
            targetTabName5 = searchEnterParam10.getTargetTabName();
        } else {
            targetTabName5 = null;
        }
        if (!Intrinsics.areEqual(targetTabName12, targetTabName5)) {
            SearchEnterParam searchEnterParam11 = eCSearchParam.getSearchEnterParam();
            if (searchEnterParam11 != null) {
                targetTabName7 = searchEnterParam11.getTargetTabName();
            } else {
                targetTabName7 = null;
            }
            eCSearchParam.setTargetTabName(targetTabName7);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setTargetTab = ");
        SearchEnterParam searchEnterParam12 = eCSearchParam.getSearchEnterParam();
        if (searchEnterParam12 != null) {
            targetTabName6 = searchEnterParam12.getTargetTabName();
        } else {
            targetTabName6 = null;
        }
        sb2.append(targetTabName6);
        Logger.d("SearchCommand", StringBuilderCache.release(sb2));
        String keyword = eCSearchParam.getKeyword();
        if (keyword != null && keyword.length() != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        boolean z4 = !z3;
        C1168310gOo.LIZIZ = System.currentTimeMillis();
        SearchEnterParam searchEnterParam13 = eCSearchParam.getSearchEnterParam();
        if (searchEnterParam13 != null) {
            ICommodityBusinessService.LIZ.getClass();
            ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
            if (iCommodityBusinessServiceLIZ != null) {
                iCommodityBusinessServiceLIZ.LIZIZ(searchEnterParam13, z4);
            }
        }
        if (!z4) {
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null && (middlePageBffCenter = ecommerceServiceLIZIZ.getMiddlePageBffCenter()) != null && middlePageBffCenter.isMiddlePageBffEnable()) {
                middlePageBffCenter.release();
                IEcMiddlePageBffManager manager = middlePageBffCenter.create();
                Intrinsics.checkNotNullParameter(manager, "manager");
                manager.prefetchMiddlePageBff(C1168310gOo.LIZ(null, eCSearchParam, null));
            }
        }
        if (EcSearchSliceSugAb.LIZ()) {
            EcomSearchSliceHelper.LIZJ();
        }
        SearchNewDesignEraAB searchNewDesignEraAB = SearchNewDesignEraAB.INSTANCE;
        if (searchNewDesignEraAB.enable() && searchNewDesignEraAB.LIZ(eCSearchParam.getEnterFrom())) {
            String searchChannel = eCSearchParam.getSearchChannel();
            if (searchChannel == null) {
                searchChannel = "";
            }
            String enterFrom = eCSearchParam.getEnterFrom();
            String enterFromSecond = eCSearchParam.getEnterFromSecond();
            if (enterFromSecond != null) {
                str2 = enterFromSecond;
            }
            InterfaceC1164140gI5 interfaceC1164140gI5LIZ = C1170630gSY.LIZ(searchChannel, enterFrom, str2, true);
            if (interfaceC1164140gI5LIZ != null) {
                ((C1170610gSW) interfaceC1164140gI5LIZ).LJ();
            }
        }
        String keyword2 = eCSearchParam.getKeyword();
        if (keyword2 != null && keyword2.length() != 0 && z) {
            C1182480glf.LJI(C1182480glf.LIZ, 8, null, null, 6);
            C1179250ggS.LIZJ = true;
            C1179250ggS.LIZJ(eCSearchParam, eCSearchParam.getTargetTabName(), false);
        }
        if (eCSearchParam.getPageType() == 0) {
            if (LIZ.contains(eCSearchParam.getEnterFrom())) {
                return LJ(context, eCSearchParam, true, z2);
            }
            LJFF(context, eCSearchParam);
            return null;
        }
        return LJ(context, eCSearchParam, false, z2);
    }
}
