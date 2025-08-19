package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.DownloadEventModel;
import com.ss.android.ugc.aweme.ad.download.depend.GameCpDownloadEventSender;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11aM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19567911aM implements C11SO {
    public InterfaceC19568211aP LIZ;

    @Override // X.C11SO
    public final void beforeSendAdEvent(DownloadEventModel downloadEventModel) {
        if (downloadEventModel == null) {
            return;
        }
        GameCpDownloadEventSender.LIZ(downloadEventModel);
    }

    public static void LJII(DownloadEventModel downloadEventModel) {
        MobClickHelper.onEvent(downloadEventModel.getCategory(), downloadEventModel.getTag(), downloadEventModel.getLabel(), String.valueOf(downloadEventModel.getAdId()), downloadEventModel.getExtValue(), downloadEventModel.getExtJson().put("log_extra", downloadEventModel.getLogExtra()));
    }

    public static boolean LJIIIIZZ(DownloadEventModel downloadEventModel) {
        String strOptString = downloadEventModel.getExtJson().optString("ad_extra_data");
        boolean zOptBoolean = false;
        if (strOptString != null && strOptString.length() != 0) {
            try {
                zOptBoolean = new JSONObject(strOptString).optBoolean("game_promote_live_ad", false);
                return zOptBoolean;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.dep.dow8", "isgapro6ad", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return zOptBoolean;
    }

    @Override // X.C11SO
    public final void LIZ(DownloadEventModel eventModel) throws JSONException {
        Intrinsics.checkNotNullParameter(eventModel, "eventModel");
        if (eventModel.getTag() != null && eventModel.getTag().equals("lynx_landing_page")) {
            try {
                new JSONObject().put("detail", eventModel.toString());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.do.dep.dow8", "sene", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        if (eventModel.isAd() && LJIIIIZZ(eventModel)) {
            LJI(eventModel);
            LIZLLL(eventModel);
        } else if (eventModel.isAd()) {
            LJI(eventModel);
        } else {
            LJII(eventModel);
        }
    }

    @Override // X.C11SO
    public final void LIZIZ(DownloadEventModel eventModel) throws JSONException {
        Intrinsics.checkNotNullParameter(eventModel, "eventModel");
        if (eventModel.getTag() != null && eventModel.getTag().equals("lynx_landing_page")) {
            try {
                new JSONObject().put("detail", eventModel.toString());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.do.dep.dow8", "senv3e", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        if (LJIIIZ(eventModel)) {
            return;
        }
        GameCpDownloadEventSender.LIZ(eventModel);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(eventModel.getV3EventName(), eventModel.getV3EventParams(), "com.ss.android.ugc.aweme.ad.download.depend.DownloadEventSender", "com.ss.android.ugc.aweme.ad.download.depend.DownloadEventSender", "realSendAdV3Event", "(Lcom/ss/android/download/api/model/DownloadEventModel;)V", "0");
        if (eventModel.isAd() && LJIIIIZZ(eventModel)) {
            LIZLLL(eventModel);
        }
    }

    public final void LIZLLL(DownloadEventModel downloadEventModel) throws JSONException {
        JSONObject jSONObject;
        if (TextUtils.equals(downloadEventModel.getLabel(), "click")) {
            return;
        }
        try {
            jSONObject = new JSONObject(downloadEventModel.getExtJson().optString("ad_extra_data"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.dep.dow8", "dou1megapro6sce", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        DownloadEventModel.Builder builder = new DownloadEventModel.Builder();
        builder.setAdId(downloadEventModel.getAdId());
        builder.setIsV3(true);
        builder.setCategory(downloadEventModel.getCategory());
        builder.setTag(downloadEventModel.getTag());
        builder.setLabel(downloadEventModel.getLabel());
        builder.setExtValue(downloadEventModel.getExtValue());
        builder.setIsAd(false);
        builder.setExtJson(jSONObject);
        builder.setParamsJson(downloadEventModel.getParamsJson());
        builder.setRefer(downloadEventModel.getRefer());
        DownloadEventModel downloadEventModelBuild = builder.build();
        Intrinsics.checkNotNull(downloadEventModelBuild);
        LIZIZ(downloadEventModelBuild);
    }

    public static boolean LJIIIZ(DownloadEventModel downloadEventModel) throws JSONException {
        String logExtra;
        long jLongValue;
        long jLongValue2;
        Long longOrNull;
        List<String> urlList;
        Long groupId;
        Long creativeId;
        UrlModel clickTrackUrlList;
        if (!downloadEventModel.isAd() || !TextUtils.equals(downloadEventModel.getLabel(), "click")) {
            return false;
        }
        Object extraObject = downloadEventModel.getExtraObject();
        List<String> clickTrackUrl = null;
        clickTrackUrl = null;
        String logExtra2 = null;
        if (extraObject instanceof AwemeRawAd) {
            AwemeRawAd awemeRawAd = (AwemeRawAd) extraObject;
            UrlModel clickTrackUrlList2 = awemeRawAd.getClickTrackUrlList();
            if (clickTrackUrlList2 != null) {
                clickTrackUrl = clickTrackUrlList2.getUrlList();
            }
            Long creativeId2 = awemeRawAd.getCreativeId();
            if (creativeId2 != null) {
                jLongValue = creativeId2.longValue();
            } else {
                jLongValue = 0;
            }
            Long groupId2 = awemeRawAd.getGroupId();
            if (groupId2 != null) {
                jLongValue2 = groupId2.longValue();
            } else {
                jLongValue2 = 0;
            }
            logExtra = awemeRawAd.getLogExtra();
        } else if (extraObject instanceof C19568111aO) {
            C19568111aO c19568111aO = (C19568111aO) extraObject;
            AwemeRawAd awemeRawAd2 = c19568111aO.LIZ;
            if (awemeRawAd2 != null && (clickTrackUrlList = awemeRawAd2.getClickTrackUrlList()) != null) {
                urlList = clickTrackUrlList.getUrlList();
            } else {
                urlList = null;
            }
            AwemeRawAd awemeRawAd3 = c19568111aO.LIZ;
            if (awemeRawAd3 != null && (creativeId = awemeRawAd3.getCreativeId()) != null) {
                jLongValue = creativeId.longValue();
            } else {
                jLongValue = 0;
            }
            AwemeRawAd awemeRawAd4 = c19568111aO.LIZ;
            if (awemeRawAd4 != null && (groupId = awemeRawAd4.getGroupId()) != null) {
                jLongValue2 = groupId.longValue();
            } else {
                jLongValue2 = 0;
            }
            AwemeRawAd awemeRawAd5 = c19568111aO.LIZ;
            if (awemeRawAd5 != null) {
                logExtra2 = awemeRawAd5.getLogExtra();
            }
            LJ(c19568111aO.LIZIZ, c19568111aO.LIZJ, downloadEventModel.getExtJson());
            logExtra = logExtra2;
            clickTrackUrl = urlList;
        } else if (extraObject instanceof C19557211Wt) {
            C19557211Wt c19557211Wt = (C19557211Wt) extraObject;
            clickTrackUrl = c19557211Wt.LJFF;
            String str = c19557211Wt.LJ;
            if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                jLongValue2 = longOrNull.longValue();
            } else {
                jLongValue2 = 0;
            }
            logExtra = c19557211Wt.LIZLLL;
            LJFF(c19557211Wt.LIZ, downloadEventModel.getExtJson());
            jLongValue = 0;
        } else {
            logExtra = null;
            jLongValue = 0;
            jLongValue2 = 0;
        }
        if (clickTrackUrl == null || clickTrackUrl.isEmpty()) {
            clickTrackUrl = downloadEventModel.getClickTrackUrl();
        }
        if (jLongValue == 0) {
            jLongValue = downloadEventModel.getAdId();
        }
        if (jLongValue2 == 0) {
            jLongValue2 = downloadEventModel.getExtValue();
        }
        if (logExtra == null || logExtra.length() == 0) {
            logExtra = downloadEventModel.getLogExtra();
        }
        String strValueOf = String.valueOf(jLongValue);
        JSONObject extJson = downloadEventModel.getExtJson();
        Intrinsics.checkNotNullExpressionValue(extJson, "getExtJson(...)");
        C21403418ij.LIZLLL(strValueOf, extJson);
        String category = downloadEventModel.getCategory();
        String tag = downloadEventModel.getTag();
        String strValueOf2 = String.valueOf(jLongValue);
        String logExtra3 = downloadEventModel.getLogExtra();
        JSONObject extJson2 = downloadEventModel.getExtJson();
        try {
            if (TextUtils.isEmpty(tag)) {
                tag = "realtime_ad";
            }
            C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ(tag, "click", strValueOf2, logExtra3, Long.toString(jLongValue2), category);
            c19818112ZcLIZ.LJIIJ(extJson2);
            c19818112ZcLIZ.LJIIIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.dep.ade1", "senv3cle", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().track("click", clickTrackUrl, Long.valueOf(jLongValue), logExtra);
        return true;
    }

    @Override // X.C11SO
    public final void LIZJ(DownloadEventModel eventModel) throws JSONException {
        String logExtra;
        long jLongValue;
        long jLongValue2;
        Long longOrNull;
        List<String> urlList;
        Long groupId;
        Long creativeId;
        UrlModel clickTrackUrlList;
        Intrinsics.checkNotNullParameter(eventModel, "eventModel");
        if (eventModel.isV3()) {
            if (!LJIIIZ(eventModel) && eventModel.isAd() && LJIIIIZZ(eventModel)) {
                LIZLLL(eventModel);
                return;
            }
            return;
        }
        if (eventModel.isAd()) {
            LJIIIZ(eventModel);
            if (LJIIIIZZ(eventModel)) {
                LIZLLL(eventModel);
                return;
            }
            return;
        }
        if (TextUtils.equals(eventModel.getLabel(), "click")) {
            Object extraObject = eventModel.getExtraObject();
            List<String> clickTrackUrl = null;
            clickTrackUrl = null;
            String logExtra2 = null;
            if (extraObject instanceof AwemeRawAd) {
                AwemeRawAd awemeRawAd = (AwemeRawAd) extraObject;
                UrlModel clickTrackUrlList2 = awemeRawAd.getClickTrackUrlList();
                if (clickTrackUrlList2 != null) {
                    clickTrackUrl = clickTrackUrlList2.getUrlList();
                }
                Long creativeId2 = awemeRawAd.getCreativeId();
                if (creativeId2 != null) {
                    jLongValue = creativeId2.longValue();
                } else {
                    jLongValue = 0;
                }
                Long groupId2 = awemeRawAd.getGroupId();
                if (groupId2 != null) {
                    jLongValue2 = groupId2.longValue();
                } else {
                    jLongValue2 = 0;
                }
                logExtra = awemeRawAd.getLogExtra();
            } else if (extraObject instanceof C19568111aO) {
                C19568111aO c19568111aO = (C19568111aO) extraObject;
                AwemeRawAd awemeRawAd2 = c19568111aO.LIZ;
                if (awemeRawAd2 != null && (clickTrackUrlList = awemeRawAd2.getClickTrackUrlList()) != null) {
                    urlList = clickTrackUrlList.getUrlList();
                } else {
                    urlList = null;
                }
                AwemeRawAd awemeRawAd3 = c19568111aO.LIZ;
                if (awemeRawAd3 != null && (creativeId = awemeRawAd3.getCreativeId()) != null) {
                    jLongValue = creativeId.longValue();
                } else {
                    jLongValue = 0;
                }
                AwemeRawAd awemeRawAd4 = c19568111aO.LIZ;
                if (awemeRawAd4 != null && (groupId = awemeRawAd4.getGroupId()) != null) {
                    jLongValue2 = groupId.longValue();
                } else {
                    jLongValue2 = 0;
                }
                AwemeRawAd awemeRawAd5 = c19568111aO.LIZ;
                if (awemeRawAd5 != null) {
                    logExtra2 = awemeRawAd5.getLogExtra();
                }
                LJ(c19568111aO.LIZIZ, c19568111aO.LIZJ, eventModel.getExtJson());
                logExtra = logExtra2;
                clickTrackUrl = urlList;
            } else if (extraObject instanceof C19557211Wt) {
                C19557211Wt c19557211Wt = (C19557211Wt) extraObject;
                clickTrackUrl = c19557211Wt.LJFF;
                String str = c19557211Wt.LJ;
                if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                    jLongValue2 = longOrNull.longValue();
                } else {
                    jLongValue2 = 0;
                }
                logExtra = c19557211Wt.LIZLLL;
                LJFF(c19557211Wt.LIZ, eventModel.getExtJson());
                jLongValue = 0;
            } else {
                logExtra = null;
                jLongValue = 0;
                jLongValue2 = 0;
            }
            if (clickTrackUrl == null || clickTrackUrl.isEmpty()) {
                clickTrackUrl = eventModel.getClickTrackUrl();
            }
            if (jLongValue == 0) {
                jLongValue = eventModel.getAdId();
            }
            if (jLongValue2 == 0) {
                jLongValue2 = eventModel.getExtValue();
            }
            if (logExtra == null || logExtra.length() == 0) {
                logExtra = eventModel.getLogExtra();
            }
            InterfaceC19568211aP interfaceC19568211aP = this.LIZ;
            if (interfaceC19568211aP != null) {
                interfaceC19568211aP.onAdDownloadEvent(AppContextManager.INSTANCE.getApplicationContext(), eventModel.getTag(), eventModel.getLabel(), String.valueOf(jLongValue), jLongValue2, eventModel.getExtJson());
            }
            ISendTrackService.LIZ.getClass();
            C930390aD4.LIZ().track("click", clickTrackUrl, Long.valueOf(jLongValue), logExtra);
            return;
        }
        LJII(eventModel);
    }

    public final void LJI(DownloadEventModel downloadEventModel) throws JSONException {
        String logExtra;
        long jLongValue;
        long jLongValue2;
        Long longOrNull;
        List<String> urlList;
        Long groupId;
        Long creativeId;
        UrlModel clickTrackUrlList;
        if (LJIIIZ(downloadEventModel)) {
            return;
        }
        Object extraObject = downloadEventModel.getExtraObject();
        List<String> clickTrackUrl = null;
        clickTrackUrl = null;
        String logExtra2 = null;
        if (extraObject instanceof AwemeRawAd) {
            AwemeRawAd awemeRawAd = (AwemeRawAd) extraObject;
            UrlModel clickTrackUrlList2 = awemeRawAd.getClickTrackUrlList();
            if (clickTrackUrlList2 != null) {
                clickTrackUrl = clickTrackUrlList2.getUrlList();
            }
            Long creativeId2 = awemeRawAd.getCreativeId();
            if (creativeId2 != null) {
                jLongValue = creativeId2.longValue();
            } else {
                jLongValue = 0;
            }
            Long groupId2 = awemeRawAd.getGroupId();
            if (groupId2 != null) {
                jLongValue2 = groupId2.longValue();
            } else {
                jLongValue2 = 0;
            }
            logExtra = awemeRawAd.getLogExtra();
        } else if (extraObject instanceof C19568111aO) {
            C19568111aO c19568111aO = (C19568111aO) extraObject;
            AwemeRawAd awemeRawAd2 = c19568111aO.LIZ;
            if (awemeRawAd2 != null && (clickTrackUrlList = awemeRawAd2.getClickTrackUrlList()) != null) {
                urlList = clickTrackUrlList.getUrlList();
            } else {
                urlList = null;
            }
            AwemeRawAd awemeRawAd3 = c19568111aO.LIZ;
            if (awemeRawAd3 != null && (creativeId = awemeRawAd3.getCreativeId()) != null) {
                jLongValue = creativeId.longValue();
            } else {
                jLongValue = 0;
            }
            AwemeRawAd awemeRawAd4 = c19568111aO.LIZ;
            if (awemeRawAd4 != null && (groupId = awemeRawAd4.getGroupId()) != null) {
                jLongValue2 = groupId.longValue();
            } else {
                jLongValue2 = 0;
            }
            AwemeRawAd awemeRawAd5 = c19568111aO.LIZ;
            if (awemeRawAd5 != null) {
                logExtra2 = awemeRawAd5.getLogExtra();
            }
            LJ(c19568111aO.LIZIZ, c19568111aO.LIZJ, downloadEventModel.getExtJson());
            logExtra = logExtra2;
            clickTrackUrl = urlList;
        } else if (extraObject instanceof C19557211Wt) {
            C19557211Wt c19557211Wt = (C19557211Wt) extraObject;
            clickTrackUrl = c19557211Wt.LJFF;
            String str = c19557211Wt.LJ;
            if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                jLongValue2 = longOrNull.longValue();
            } else {
                jLongValue2 = 0;
            }
            logExtra = c19557211Wt.LIZLLL;
            LJFF(c19557211Wt.LIZ, downloadEventModel.getExtJson());
            jLongValue = 0;
        } else {
            logExtra = null;
            jLongValue = 0;
            jLongValue2 = 0;
        }
        if (clickTrackUrl == null || clickTrackUrl.isEmpty()) {
            clickTrackUrl = downloadEventModel.getClickTrackUrl();
        }
        if (jLongValue == 0) {
            jLongValue = downloadEventModel.getAdId();
        }
        if (jLongValue2 == 0) {
            jLongValue2 = downloadEventModel.getExtValue();
        }
        if (logExtra == null || logExtra.length() == 0) {
            logExtra = downloadEventModel.getLogExtra();
        }
        if (TextUtils.equals("click", downloadEventModel.getLabel())) {
            InterfaceC19568211aP interfaceC19568211aP = this.LIZ;
            if (interfaceC19568211aP != null) {
                interfaceC19568211aP.onAdDownloadEvent(AppContextManager.INSTANCE.getApplicationContext(), downloadEventModel.getTag(), downloadEventModel.getLabel(), String.valueOf(jLongValue), jLongValue2, downloadEventModel.getExtJson());
            }
        } else {
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            String tag = downloadEventModel.getTag();
            Intrinsics.checkNotNullExpressionValue(tag, "getTag(...)");
            String label = downloadEventModel.getLabel();
            Intrinsics.checkNotNullExpressionValue(label, "getLabel(...)");
            C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ(tag, label, String.valueOf(jLongValue), null, String.valueOf(jLongValue2), null);
            c19818112ZcLIZ.LJIIJ(downloadEventModel.getExtJson());
            c19818112ZcLIZ.LJIIIZ();
        }
        if (TextUtils.equals(downloadEventModel.getLabel(), "click")) {
            ISendTrackService.LIZ.getClass();
            C930390aD4.LIZ().track("click", clickTrackUrl, Long.valueOf(jLongValue), logExtra);
        }
    }

    public static void LJFF(String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject != null && str != null) {
            try {
                if (str.length() > 0 && !jSONObject.has("refer")) {
                    jSONObject.put("refer", str);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.dep.dow8", "fil1ext1jforif", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LJ(String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3;
        if (jSONObject2 == null) {
            return;
        }
        if (str != null) {
            try {
                if (str.length() > 0 && !jSONObject2.has("refer")) {
                    jSONObject2.put("refer", str);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.dep.dow8", "fil1ext1j", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        if (jSONObject != null) {
            Object objOpt = jSONObject2.opt("ad_extra_data");
            if (objOpt instanceof JSONObject) {
                jSONObject3 = (JSONObject) objOpt;
            } else if (objOpt instanceof String) {
                jSONObject3 = new JSONObject((String) objOpt);
            } else {
                jSONObject3 = new JSONObject();
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject3.put(next, jSONObject.opt(next));
            }
            jSONObject2.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
        }
    }
}
