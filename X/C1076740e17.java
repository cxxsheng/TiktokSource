package X;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.misc.LRUCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.comment.model.RelatedSearchViewStruct;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.experiment.PredictExp;
import com.ss.android.ugc.aweme.experiment.SearchEntrancePoiConfSettings;
import com.ss.android.ugc.aweme.experiment.SearchEntrancePoiConfig;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.utils.NearbyPageSourceHelper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.partshow.JumpEntranceInfo;
import com.ss.android.ugc.aweme.partshow.SearchPartShowService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.settings.VSearchRsEntranceSettings;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS54S1300000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0e17, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076740e17 {
    public static final C1076740e17 LIZ = new C1076740e17();
    public static WeakReference<SearchTouchDelegate> LIZIZ;
    public static boolean LIZJ;

    public static C21578819Qh LJFF(String str) {
        if (str != null) {
            return (C21578819Qh) GsonUtil.fromJson(str, C21578819Qh.class);
        }
        return null;
    }

    public static HashMap LIZLLL(String str) {
        try {
            String strLJ = LJ(str);
            if (strLJ == null) {
                return new HashMap();
            }
            Object objFromJson = GsonUtil.getGson().fromJson(strLJ, new TypeToken<HashMap<String, String>>() { // from class: X.08Bi
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (HashMap) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com4.uti.com75", "gexlma", "java/lang/Exception", ProfileManager.VERSION);
            return new HashMap();
        }
    }

    public static String LJ(String str) {
        try {
            Map map = (Map) GsonUtil.fromJson(str, Map.class);
            if (map == null) {
                return null;
            }
            Object obj = map.get("log_pb");
            if (!(obj instanceof String)) {
                return null;
            }
            return (String) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com4.uti.com75", "gexlstr2", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, java.lang.Object, java.lang.String] */
    public static String LIZ(Aweme aweme, String str) throws JSONException {
        int i;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                boolean zOptBoolean = jSONObject.optBoolean("ecpm_boost_tag");
                String strOptString = jSONObject.optString("qrec_for_search");
                String strOptString2 = jSONObject.optString("search_params");
                String strOptString3 = jSONObject.optString("client_engine_extra");
                JSONObject jSONObject2 = new JSONObject();
                if (StringExtKt.isNotNullOrEmpty(strOptString3)) {
                    try {
                        JSONObject jSONObject3 = new JSONObject(strOptString3);
                        Iterator<String> itKeys = jSONObject3.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject2.putOpt(next, jSONObject3.opt(next));
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com4.uti.com75", "bucliengex", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                boolean z = true;
                if (zOptBoolean) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject2.put("boost_ecom_word", i);
                jSONObject2.put("qrec_for_search", strOptString);
                if (strOptString2 != null && strOptString2.length() != 0) {
                    z = false;
                }
                if (!z) {
                    jSONObject2.put("search_ecom_params", strOptString2);
                }
                ?? Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "run(...)");
                objectRef.element = Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com4.uti.com75", "bucliengex", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        String strAppendClientEngineExtra = C1IUN.LIZJ.LLLLLL().appendClientEngineExtra((String) objectRef.element, aweme);
        if (strAppendClientEngineExtra == null) {
            return "";
        }
        return strAppendClientEngineExtra;
    }

    public static Uri.Builder LIZIZ(Aweme aweme, String str, String str2) {
        String str3;
        AwemeRawAd awemeRawAdLIZIZ;
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("aweme").authority("search").appendQueryParameter("keyword", str);
        if (aweme != null && aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getSearchWordType() == 1) {
            str3 = "ad_comment_related_search_zhongcao";
        } else if (C03OB.LIZ(aweme)) {
            str3 = "comment_related_search_qishui";
        } else {
            str3 = "comment_related_search";
        }
        return builderAppendQueryParameter.appendQueryParameter("search_from", str3).appendQueryParameter("enter_from", str2);
    }

    public static RelatedSearchViewStruct LIZJ(RelatedSearchViewStruct relatedSearchViewStruct, Aweme aweme, String str) {
        String aid;
        String aid2;
        String strLJ;
        LRUCache<String, RelatedSearchViewStruct> lRUCache = C968260bC9.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        String aid3 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append('_');
        sb.append(str);
        if (lRUCache.get(StringBuilderCache.release(sb)) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            sb2.append(aid2);
            sb2.append('_');
            sb2.append(str);
            RelatedSearchViewStruct relatedSearchViewStruct2 = lRUCache.get(StringBuilderCache.release(sb2));
            if (relatedSearchViewStruct2 != null) {
                strLJ = relatedSearchViewStruct2.LJ();
            } else {
                strLJ = null;
            }
            if (Intrinsics.areEqual(strLJ, str)) {
                StringBuilder sb3 = StringBuilderCache.get();
                if (aweme != null) {
                    aid3 = aweme.getAid();
                }
                sb3.append(aid3);
                sb3.append('_');
                sb3.append(str);
                return lRUCache.get(StringBuilderCache.release(sb3));
            }
            return relatedSearchViewStruct;
        }
        return relatedSearchViewStruct;
    }

    public static void LJI(RelatedSearchViewStruct relatedSearchViewStruct, Aweme aweme, String eventType, String str, String str2) {
        FragmentActivity fragmentActivity;
        String str3;
        String strLJFF;
        boolean z;
        String simpleName;
        Uri uriBuild;
        String aid;
        String requestId;
        boolean z2;
        Integer numValueOf;
        String aid2;
        Bundle partShowParam;
        long jCurrentTimeMillis;
        AwemeStatus status;
        String str4;
        Integer numValueOf2;
        String strLJII;
        JSONObject jSONObjectOrNull;
        String strOptString;
        FragmentActivity fragmentActivity2;
        String str5;
        String strLJIJI;
        String aid3;
        String requestId2;
        Integer numValueOf3;
        long jCurrentTimeMillis2;
        AwemeStatus status2;
        String str6;
        Integer numValueOf4;
        String strOptString2;
        AwemeStatus status3;
        AwemeStatus status4;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (relatedSearchViewStruct == null) {
            EnsureManager.ensureNotReachHere("struct is null");
            return;
        }
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        Activity currentActivity = appMonitor.getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) currentActivity;
        } else {
            fragmentActivity = null;
        }
        if (aweme != null && (status4 = aweme.getStatus()) != null) {
            str3 = status4.awemeId;
        } else {
            str3 = null;
        }
        C21578819Qh c21578819QhLJFF = LJFF(relatedSearchViewStruct.LJII());
        if (c21578819QhLJFF != null) {
            strLJFF = c21578819QhLJFF.LJFF();
        } else {
            strLJFF = null;
        }
        if (Intrinsics.areEqual(strLJFF, "visual") && fragmentActivity != null && ((Boolean) VSearchRsEntranceSettings.LIZ.getValue()).booleanValue()) {
            AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
            asyncServiceFrom.withDialog(fragmentActivity);
            asyncServiceFrom.execute(new ALambdaS54S1300000_24(fragmentActivity, aweme, relatedSearchViewStruct, eventType, 4)).onFailure(AFLambdaS377S0000000_19.get$arr$(449));
            return;
        }
        if (str != null && str2 != null) {
            z = true;
        } else {
            z = false;
        }
        String str7 = "video_detail";
        String strRelease = "homepage_fresh_2";
        if (PredictExp.LIZ() && z) {
            Activity currentActivity2 = appMonitor.getCurrentActivity();
            if (currentActivity2 instanceof FragmentActivity) {
                fragmentActivity2 = (FragmentActivity) currentActivity2;
            } else {
                fragmentActivity2 = null;
            }
            if (aweme != null && (status3 = aweme.getStatus()) != null) {
                str5 = status3.awemeId;
            } else {
                str5 = null;
            }
            if (!Intrinsics.areEqual(eventType, "homepage_fresh")) {
                strRelease = eventType;
            }
            Activity currentActivity3 = appMonitor.getCurrentActivity();
            if (currentActivity3 != null) {
                strLJIJI = currentActivity3.getClass().getSimpleName();
            } else {
                strLJIJI = null;
            }
            SearchEntrancePoiConfig searchEntrancePoiConfig = SearchEntrancePoiConfSettings.INSTANCE.getSearchEntrancePoiConfig(eventType);
            if (searchEntrancePoiConfig != null && !NearbyPageSourceHelper.INSTANCE.isFromNearbyWithSingleStyle(eventType)) {
                strLJIJI = C2401111IsM.LIZIZ.LJIJI();
                String innerStreamSelfEnterFrom = searchEntrancePoiConfig.getInnerStreamSelfEnterFrom();
                if (innerStreamSelfEnterFrom == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append("_video_detail");
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = innerStreamSelfEnterFrom;
                }
                if (!searchEntrancePoiConfig.getInnerStreamShouldAppendEnterFromSecond() || strLJIJI == null || strLJIJI.length() == 0) {
                    strLJIJI = "video_detail";
                }
            }
            Uri.Builder builderLIZIZ = LIZIZ(aweme, relatedSearchViewStruct.LIZIZ(), strRelease);
            if (builderLIZIZ != null) {
                if (aweme != null) {
                    aid3 = aweme.getAid();
                } else {
                    aid3 = null;
                }
                builderLIZIZ.appendQueryParameter("group_id", aid3);
                builderLIZIZ.appendQueryParameter("needBack2Origin", ProfileManager.VERSION);
                builderLIZIZ.appendQueryParameter("is_anchor", ProfileManager.VERSION);
                builderLIZIZ.appendQueryParameter("comment_word_query_id", relatedSearchViewStruct.LJIJJLI());
                if (aweme != null) {
                    requestId2 = aweme.getRequestId();
                } else {
                    requestId2 = null;
                }
                builderLIZIZ.appendQueryParameter("search_qrec_impr_id", requestId2);
                builderLIZIZ.appendQueryParameter("enter_from_second", "homepage_comment");
                builderLIZIZ.appendQueryParameter("previous_page", eventType);
                builderLIZIZ.appendQueryParameter("enter_from_second", strLJIJI);
                C1076740e17 c1076740e17 = LIZ;
                String strLJII2 = relatedSearchViewStruct.LJII();
                c1076740e17.getClass();
                builderLIZIZ.appendQueryParameter("suggest_words_extra", LJ(strLJII2));
                builderLIZIZ.appendQueryParameter("client_engine_extra", LIZ(aweme, relatedSearchViewStruct.LJII()));
                builderLIZIZ.appendQueryParameter("search_style", LiveAudienceAvatarConfig.DEFAULT);
                builderLIZIZ.appendQueryParameter("aweme_id", str5);
                IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
                Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
                if (str5 == null) {
                    str5 = "";
                }
                builderLIZIZ.appendQueryParameter("danmu_is_show", String.valueOf(iDanmakuServiceLIZ.isAnyDanmakuShown(str5)));
                JSONObject jSONObjectLJFF = relatedSearchViewStruct.LJFF();
                if (jSONObjectLJFF != null && (strOptString2 = jSONObjectLJFF.optString("resp_from")) != null && strOptString2.length() != 0) {
                    builderLIZIZ.appendQueryParameter("resp_from", strOptString2);
                }
                if (str != null && str2 != null) {
                    builderLIZIZ.appendQueryParameter("predict_id", str);
                    builderLIZIZ.appendQueryParameter("predict_type", str2);
                }
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    numValueOf3 = Integer.valueOf(awemeRawAdLIZIZ.getProductType());
                } else {
                    numValueOf3 = null;
                }
                if (C0G0D.LJI(numValueOf3) > 0) {
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ2 != null) {
                        numValueOf4 = Integer.valueOf(awemeRawAdLIZIZ2.getProductType());
                    } else {
                        numValueOf4 = null;
                    }
                    builderLIZIZ.appendQueryParameter("product_type", String.valueOf(numValueOf4));
                }
                if (fragmentActivity2 != null) {
                    if (aweme != null && (status2 = aweme.getStatus()) != null && (str6 = status2.awemeId) != null) {
                        boolean z3 = C1167410gNM.LIZ;
                        jCurrentTimeMillis2 = C1167410gNM.LIZ(((C1167420gNN) ViewModelProviders.of(fragmentActivity2).get(C1167420gNN.class)).Zk1(str6));
                    } else {
                        boolean z4 = C1167410gNM.LIZ;
                        jCurrentTimeMillis2 = System.currentTimeMillis();
                    }
                    builderLIZIZ.appendQueryParameter("feed_play_duration_for_total", String.valueOf(jCurrentTimeMillis2));
                }
                Uri uriBuild2 = builderLIZIZ.build();
                if (uriBuild2 != null) {
                    C1IUN.LIZJ.LL().LIZ(uriBuild2);
                    return;
                }
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(eventType, "homepage_fresh")) {
            strRelease = eventType;
        }
        Activity currentActivity4 = appMonitor.getCurrentActivity();
        if (currentActivity4 != null) {
            simpleName = currentActivity4.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        SearchEntrancePoiConfig searchEntrancePoiConfig2 = SearchEntrancePoiConfSettings.INSTANCE.getSearchEntrancePoiConfig(eventType);
        if (searchEntrancePoiConfig2 != null && !NearbyPageSourceHelper.INSTANCE.isFromNearbyWithSingleStyle(eventType)) {
            String strLJIJI2 = C2401111IsM.LIZIZ.LJIJI();
            String innerStreamSelfEnterFrom2 = searchEntrancePoiConfig2.getInnerStreamSelfEnterFrom();
            if (innerStreamSelfEnterFrom2 == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("_video_detail");
                strRelease = StringBuilderCache.release(sb2);
            } else {
                strRelease = innerStreamSelfEnterFrom2;
            }
            if (searchEntrancePoiConfig2.getInnerStreamShouldAppendEnterFromSecond() && strLJIJI2 != null && strLJIJI2.length() != 0) {
                str7 = strLJIJI2;
            }
        } else {
            str7 = simpleName;
        }
        Uri.Builder builderLIZIZ2 = LIZIZ(aweme, relatedSearchViewStruct.LIZIZ(), strRelease);
        if (builderLIZIZ2 != null) {
            uriBuild = builderLIZIZ2.build();
        } else {
            uriBuild = null;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(appMonitor.getCurrentActivity(), String.valueOf(uriBuild));
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        smartRouteBuildRoute.withParam("group_id", aid);
        smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
        smartRouteBuildRoute.withParam("is_anchor", ProfileManager.VERSION);
        smartRouteBuildRoute.withParam("comment_word_query_id", relatedSearchViewStruct.LJIJJLI());
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        smartRouteBuildRoute.withParam("search_qrec_impr_id", requestId);
        smartRouteBuildRoute.withParam("enter_from_second", "homepage_comment");
        smartRouteBuildRoute.withParam("previous_page", eventType);
        smartRouteBuildRoute.withParam("enter_from_second", str7);
        smartRouteBuildRoute.withParam("suggest_words_extra", LJ(relatedSearchViewStruct.LJII()));
        smartRouteBuildRoute.withParam("client_engine_extra", LIZ(aweme, relatedSearchViewStruct.LJII()));
        smartRouteBuildRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
        smartRouteBuildRoute.withParam("aweme_id", str3);
        IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
        if (str3 == null) {
            str3 = "";
        }
        smartRouteBuildRoute.withParam("danmu_is_show", iDanmakuServiceLIZ2.isAnyDanmakuShown(str3));
        JSONObject jSONObjectLJFF2 = relatedSearchViewStruct.LJFF();
        if (jSONObjectLJFF2 != null && (strOptString = jSONObjectLJFF2.optString("resp_from")) != null && strOptString.length() != 0) {
            smartRouteBuildRoute.withParam("resp_from", strOptString);
        }
        if (AppContextManager.INSTANCE.isLegou() && (strLJII = relatedSearchViewStruct.LJII()) != null && (jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(strLJII)) != null && jSONObjectOrNull.optInt("jump_goods") == 1) {
            smartRouteBuildRoute.withParam("type", "goods");
        }
        if (str != null && str2 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        smartRouteBuildRoute.withParam("is_predict", z2);
        if (z2) {
            smartRouteBuildRoute.withParam("predict_id", str);
            smartRouteBuildRoute.withParam("predict_type", str2);
        }
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null) {
            numValueOf = Integer.valueOf(awemeRawAdLIZIZ3.getProductType());
        } else {
            numValueOf = null;
        }
        if (C0G0D.LJI(numValueOf) > 0) {
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ4 != null) {
                numValueOf2 = Integer.valueOf(awemeRawAdLIZIZ4.getProductType());
            } else {
                numValueOf2 = null;
            }
            smartRouteBuildRoute.withParam("product_type", numValueOf2);
        }
        if (fragmentActivity != null) {
            if (aweme != null && (status = aweme.getStatus()) != null && (str4 = status.awemeId) != null) {
                boolean z5 = C1167410gNM.LIZ;
                jCurrentTimeMillis = C1167410gNM.LIZ(((C1167420gNN) ViewModelProviders.of(fragmentActivity).get(C1167420gNN.class)).Zk1(str4));
            } else {
                boolean z6 = C1167410gNM.LIZ;
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            smartRouteBuildRoute.withParam("feed_play_duration_for_total", jCurrentTimeMillis);
        }
        SearchPartShowService searchPartShowServiceD = C1IUN.LIZJ.D();
        if (searchPartShowServiceD != null && (partShowParam = searchPartShowServiceD.getPartShowParam(new JumpEntranceInfo(fragmentActivity, "entrance_comment_stick_word", eventType, aweme), relatedSearchViewStruct.LJFF())) != null) {
            smartRouteBuildRoute.withParam(partShowParam);
        }
        smartRouteBuildRoute.open();
        LRUCache<String, RelatedSearchViewStruct> lRUCache = C968260bC9.LIZJ;
        StringBuilder sb3 = StringBuilderCache.get();
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        sb3.append(aid2);
        sb3.append('_');
        sb3.append(eventType);
        RelatedSearchViewStruct relatedSearchViewStruct2 = lRUCache.get(StringBuilderCache.release(sb3));
        if (relatedSearchViewStruct2 != null) {
            relatedSearchViewStruct2.LJJIII(true);
        }
    }
}
