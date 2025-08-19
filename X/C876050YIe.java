package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.discover.absettings.EcomSearchCardBcmSupport;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.SingleFeatureUploadHandlerKt;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEvent;
import com.ss.android.ugc.aweme.search.mob.BaseMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YIe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C876050YIe {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LJIIJ(Map<String, ? extends Object> map) {
        String str;
        if (map != null && map.containsKey("creative_id")) {
            Object obj = map.get("creative_id");
            String str2 = null;
            if ((obj instanceof String) && (str = (String) obj) != null) {
                Object obj2 = map.get("log_extra");
                if (obj2 instanceof String) {
                    str2 = (String) obj2;
                }
                AdLogService.LJI().LIZ("result_ad", "feedback_hidden", str, str2, null, null).LJIIIZ();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LJ(com.ss.android.ugc.aweme.search.mob.ItemMobParam r6, com.ss.android.ugc.aweme.feed.model.AwemeRawAd r7) throws org.json.JSONException {
        /*
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            boolean r0 = X.C861680XkR.LIZ()
            if (r0 != 0) goto Lc
            return r5
        Lc:
            java.lang.String r1 = "search_id"
            java.lang.String r2 = ""
            if (r6 == 0) goto L16
            java.lang.String r0 = r6.LJIIL     // Catch: org.json.JSONException -> L6b
            if (r0 != 0) goto L17
        L16:
            r0 = r2
        L17:
            r5.put(r1, r0)     // Catch: org.json.JSONException -> L6b
            java.lang.String r1 = "search_result_id"
            if (r7 == 0) goto L25
            java.lang.String r0 = r7.getCreativeIdStr()     // Catch: org.json.JSONException -> L6b
            if (r0 == 0) goto L25
            r2 = r0
        L25:
            r5.put(r1, r2)     // Catch: org.json.JSONException -> L6b
            java.lang.String r1 = "value"
            r2 = 0
            if (r7 == 0) goto L47
            java.lang.String r0 = r7.getCreativeIdStr()     // Catch: org.json.JSONException -> L6b
        L31:
            r5.put(r1, r0)     // Catch: org.json.JSONException -> L6b
            java.lang.String r1 = "search_enter_from_merge"
            if (r6 == 0) goto L45
            java.lang.String r0 = r6.LJII     // Catch: org.json.JSONException -> L6b
        L3a:
            r5.put(r1, r0)     // Catch: org.json.JSONException -> L6b
            java.lang.String r1 = "is_ad"
            java.lang.String r0 = "true"
            r5.put(r1, r0)     // Catch: org.json.JSONException -> L6b
            goto L49
        L45:
            r0 = r2
            goto L3a
        L47:
            r0 = r2
            goto L31
        L49:
            if (r6 == 0) goto L54
            java.lang.String r1 = r6.LJJJLL     // Catch: org.json.JSONException -> L6b
            if (r1 == 0) goto L54
            java.lang.String r0 = "column_type"
            r5.put(r0, r1)     // Catch: org.json.JSONException -> L6b
        L54:
            boolean r0 = X.C877410YNk.LJIILJJIL(r7)     // Catch: org.json.JSONException -> L6b
            if (r0 == 0) goto L77
            java.lang.String r1 = "is_other_channel"
            java.lang.String r0 = "effective_ad"
            r5.put(r1, r0)     // Catch: org.json.JSONException -> L6b
            java.lang.String r0 = "enter_from"
            if (r6 == 0) goto L67
            java.lang.String r2 = r6.LJII     // Catch: org.json.JSONException -> L6b
        L67:
            r5.put(r0, r2)     // Catch: org.json.JSONException -> L6b
            return r5
        L6b:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com1.ut.sea37"
            java.lang.String r2 = "buseap"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L77:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C876050YIe.LJ(com.ss.android.ugc.aweme.search.mob.ItemMobParam, com.ss.android.ugc.aweme.feed.model.AwemeRawAd):org.json.JSONObject");
    }

    public static JSONObject LIZJ(Aweme aweme, String previousPage) throws JSONException {
        String creativeIdStr;
        String creativeIdStr2;
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject(ProfileMobEvent.LIZIZ(aweme, previousPage));
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("search_id", C1176270gbe.LJIILL);
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            String logExtra = null;
            if (awemeRawAdLIZIZ != null) {
                creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            jSONObject4.put("search_result_id", creativeIdStr);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                creativeIdStr2 = awemeRawAdLIZIZ2.getCreativeIdStr();
            } else {
                creativeIdStr2 = null;
            }
            jSONObject4.put("value", creativeIdStr2);
            jSONObject4.put("previous_page", "general_search");
            jSONObject4.put("is_ad", "true");
            jSONObject4.put("search_jump", ProfileManager.VERSION);
            jSONObject3.put("search_params", jSONObject4);
            JSONObject jSONObject5 = new JSONObject();
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 != null) {
                logExtra = awemeRawAdLIZIZ3.getLogExtra();
            }
            jSONObject5.put("log_extra", logExtra);
            jSONObject3.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5));
            jSONObject.put("event_params", jSONObject3);
            jSONObject.put("event_list", O.C(jSONObject2.optString("event_list"), ",order_submit_success"));
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.sea37", "buemaj", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    @JvmStatic
    public static final JSONObject LJFF(String enterMethod, String str, JSONObject searchParams) throws JSONException {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        JSONObject jSONObject = new JSONObject();
        if (!C861680XkR.LIZ()) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("search_params", searchParams);
        jSONObject.put("live_tracker_params", jSONObject2);
        if (str != null) {
            jSONObject.put("log_extra", str);
        }
        jSONObject.put("enter_from_merge", "ad_link_search");
        jSONObject.put("enter_method", enterMethod);
        return jSONObject;
    }

    @JvmStatic
    public static final void LIZ(AwemeRawAd awemeRawAd, AbstractC20793016Ib<?> event, boolean z) {
        String listResultType;
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C861680XkR.LIZ() && awemeRawAd != null) {
            String str = "0";
            event.LIZLLL("is_fullscreen", "0");
            if (event instanceof BaseMobEvent) {
                ((BaseMobEvent) event).LJJI("search_result_id", awemeRawAd.getCreativeIdStr());
            } else {
                event.LIZLLL("search_result_id", awemeRawAd.getCreativeIdStr());
            }
            event.LIZLLL("log_extra", awemeRawAd.getLogExtra());
            event.LIZLLL("value", awemeRawAd.getCreativeIdStr());
            if (z) {
                event.LIZLLL("list_item_id", awemeRawAd.getCreativeIdStr());
            }
            if (C877410YNk.LJIILJJIL(awemeRawAd)) {
                event.LIZLLL("token_type", C877410YNk.LJIIJJI(awemeRawAd));
                event.LIZLLL("is_other_channel", "effective_ad");
            }
            if (awemeRawAd.isSearchFirstLocalLiveAd()) {
                AdEventData adEventData = awemeRawAd.getAdEventData();
                if (adEventData != null && (string = Integer.valueOf(adEventData.isAladdin()).toString()) != null) {
                    str = string;
                }
                event.LIZLLL("is_aladdin", str);
                AdEventData adEventData2 = awemeRawAd.getAdEventData();
                if (adEventData2 == null || (listResultType = adEventData2.getListResultType()) == null) {
                    listResultType = "aweme_live";
                }
                event.LIZLLL("list_result_type", listResultType);
            }
        }
    }

    @JvmStatic
    public static final void LIZIZ(AwemeRawAd awemeRawAd, AbstractC20793016Ib<?> event, String tokenType) {
        String tokenType2;
        String anchorId;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        if (C861680XkR.LIZ() && awemeRawAd != null) {
            AdEventData adEventData = awemeRawAd.getAdEventData();
            if (adEventData != null) {
                tokenType2 = adEventData.getTokenType();
            } else {
                tokenType2 = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(tokenType2)) {
                tokenType = tokenType2;
            }
            if (event instanceof BaseMobEvent) {
                BaseMobEvent baseMobEvent = (BaseMobEvent) event;
                baseMobEvent.LJJI("token_type", tokenType);
                baseMobEvent.LJJI("search_result_id", awemeRawAd.getCreativeIdStr());
            } else {
                event.LIZLLL("search_result_id", awemeRawAd.getCreativeIdStr());
            }
            event.LIZLLL("log_extra", awemeRawAd.getLogExtra());
            event.LIZLLL("value", awemeRawAd.getCreativeIdStr());
            if (StringUtilsKt.isNonNullOrEmpty(tokenType)) {
                event.LIZLLL("token_type", tokenType);
            }
            event.LIZLLL("result_source", "ad");
            if (C877410YNk.LJIILJJIL(awemeRawAd)) {
                event.LIZLLL("is_other_channel", "effective_ad");
            }
            if (awemeRawAd.isSearchFirstLocalLiveAd()) {
                event.LIZLLL("is_other_channel", "effective_ad");
                AdEventData adEventData2 = awemeRawAd.getAdEventData();
                if (adEventData2 != null && (anchorId = adEventData2.getAnchorId()) != null) {
                    event.LIZLLL("anchor_id", anchorId);
                }
                try {
                    String lynxRawData = awemeRawAd.getLynxRawData();
                    if (lynxRawData == null) {
                        lynxRawData = "";
                    }
                    event.LIZLLL("has_delivery", String.valueOf(new JSONObject(lynxRawData).optBoolean("local_live_ad_precise_user_search_has_delivery")));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.sea37", "apadp", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public static String LJIIIZ(Aweme aweme, ItemMobParam itemMobParam, String str) throws JSONException {
        C1B0H c1b0h = new C1B0H(str);
        if (!C861680XkR.LIZ()) {
            return c1b0h.toString();
        }
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "user/profile", false, 2, (Object) null)) {
            c1b0h.LIZIZ("enter_from", "general_search");
            c1b0h.LIZIZ("event_map_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZJ(aweme, "general_search")));
            c1b0h.LIZIZ("silent_param", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YFS.LIZIZ("general_search")));
            String strLIZJ = c1b0h.LIZJ();
            strLIZJ.toString();
            return strLIZJ;
        }
        c1b0h.LIZIZ("meta_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJI(itemMobParam, AwemeRawAdExtensions.LIZIZ(aweme), "store_page", "brand_ad_video", null, null)));
        JSONObject jSONObjectLJ = LJ(itemMobParam, AwemeRawAdExtensions.LIZIZ(aweme));
        jSONObjectLJ.put("previous_page", "general_search");
        jSONObjectLJ.put("search_jump", ProfileManager.VERSION);
        c1b0h.LIZIZ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ));
        String strLIZJ2 = c1b0h.LIZJ();
        strLIZJ2.toString();
        return strLIZJ2;
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r19, com.ss.android.ugc.aweme.search.mob.ItemMobParam r20, int r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C876050YIe.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.search.mob.ItemMobParam, int):org.json.JSONObject");
    }

    @JvmStatic
    public static final JSONObject LJII(JSONObject jSONObject, String str, String str2, boolean z) {
        if (!C861680XkR.LIZ()) {
            return new JSONObject();
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.putOpt("search_id", str);
        if (StringUtilsKt.isNonNullOrEmpty(null)) {
            jSONObject.putOpt("list_item_id", null);
        }
        jSONObject.putOpt("search_result_id", str2);
        jSONObject.putOpt("previous_page", "general_search");
        jSONObject.putOpt("search_enter_from_merge", "general_search");
        jSONObject.putOpt("search_jump", ProfileManager.VERSION);
        jSONObject.putOpt("value", str2);
        jSONObject.putOpt("is_ad", "true");
        if (z) {
            jSONObject.putOpt("is_other_channel", "effective_ad");
        }
        return jSONObject;
    }

    public static void LJIIIIZZ(ItemMobParam itemMobParam, AwemeRawAd awemeRawAd, String buttonType, String tokenType) {
        Map<String, ? extends Object> map;
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        AdEventData adEventData;
        String tokenType2;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        if (C861680XkR.LIZ() && itemMobParam != null) {
            SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(itemMobParam);
            searchResultClickMobEvent.LJJLIIIJL(itemMobParam.LJIILLIIL);
            searchResultClickMobEvent.LJJLIIIJ(itemMobParam.LJIILJJIL);
            searchResultClickMobEvent.LJJLL(itemMobParam.LJIIL);
            String creativeIdStr = null;
            if (awemeRawAd != null) {
                creativeIdStr = awemeRawAd.getCreativeIdStr();
            }
            searchResultClickMobEvent.LJLI(creativeIdStr);
            searchResultClickMobEvent.LJJZ(itemMobParam.LJFF);
            searchResultClickMobEvent.LJJLIIJ(Integer.valueOf(itemMobParam.LJIIZILJ));
            searchResultClickMobEvent.LJJIJIIJI(itemMobParam.LJII);
            searchResultClickMobEvent.LJLLI("0");
            searchResultClickMobEvent.LJJI("button_type", buttonType);
            if (awemeRawAd != null && (adEventData = awemeRawAd.getAdEventData()) != null && (tokenType2 = adEventData.getTokenType()) != null && tokenType2.length() > 0) {
                tokenType = tokenType2;
            }
            LIZIZ(awemeRawAd, searchResultClickMobEvent, tokenType);
            if (C877410YNk.LJIILJJIL(awemeRawAd)) {
                searchResultClickMobEvent.LIZLLL("is_other_channel", "effective_ad");
            }
            if (EcomSearchCardBcmSupport.LIZ() && (map = itemMobParam.LJJLJ) != null && (setEntrySet = map.entrySet()) != null) {
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    searchResultClickMobEvent.LIZLLL((String) entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
            searchResultClickMobEvent.post();
        }
    }

    @JvmStatic
    public static final JSONObject LJI(ItemMobParam itemMobParam, AwemeRawAd awemeRawAd, String enterFromMerge, String sourceMethod, String str, JSONObject jSONObject) throws JSONException {
        String logExtra;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        JSONObject jSONObject2 = new JSONObject();
        if (!C861680XkR.LIZ()) {
            return jSONObject2;
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject != null) {
            SingleFeatureUploadHandlerKt.putAll(jSONObject3, jSONObject);
        }
        JSONObject jSONObjectLJ = LJ(itemMobParam, awemeRawAd);
        jSONObjectLJ.put("previous_page", "general_search");
        jSONObjectLJ.put("search_jump", ProfileManager.VERSION);
        jSONObject3.put("search_params", jSONObjectLJ);
        if (StringUtilsKt.isNonNullOrEmpty(enterFromMerge)) {
            jSONObject3.put("enter_from_merge", enterFromMerge);
        }
        jSONObject3.put("carrier_source", "general_search");
        jSONObject3.put("source_method", sourceMethod);
        jSONObject2.put("entrance_info", jSONObject3);
        if (awemeRawAd != null) {
            logExtra = awemeRawAd.getLogExtra();
        } else {
            logExtra = null;
        }
        jSONObject3.put("log_extra", logExtra);
        if (str != null) {
            try {
                objCreateFailure = jSONObject3.put("group_id", str);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.sea37", "con6met1entip", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        return jSONObject2;
    }
}
