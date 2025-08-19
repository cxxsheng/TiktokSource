package X;

import android.net.Uri;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.model.playback.ECReplayVideo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackRequest;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.playback.ExplainReplaySubTitle;
import com.bytedance.android.ec.model.playback.LogExtraData;
import com.bytedance.android.ec.model.playback.PlaybackEventExtraData;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.playback.applog.ExplainPlayBackPDPEntryLogExtra;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0OFn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C620560OFn {
    public static C620530OFk LIZ(String url) {
        String strOptString;
        JSONObject jSONObjectLIZJ;
        String str;
        Integer numValueOf;
        ExplainPlaybackVideoInfo explainPlaybackVideoInfo;
        ECReplayVideo eCReplayVideo;
        List list;
        String queryParameter;
        Object objCreateFailure;
        String queryParameter2;
        Object objCreateFailure2;
        String queryParameter3;
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        String strLIZIZ = C620250OEi.LIZIZ(uri.getQueryParameter("promotion_id"));
        String strLIZIZ2 = C620250OEi.LIZIZ(uri.getQueryParameter("fragment_id"));
        String strLIZIZ3 = C620250OEi.LIZIZ(uri.getQueryParameter("room_id"));
        String strLIZIZ4 = C620250OEi.LIZIZ(uri.getQueryParameter("author_id"));
        String strLIZIZ5 = C620250OEi.LIZIZ(uri.getQueryParameter("sec_author_id"));
        String queryParameter4 = uri.getQueryParameter("entrance_info");
        String queryParameter5 = uri.getQueryParameter("source_page");
        if (queryParameter5 == null || queryParameter5.length() <= 0) {
            if (queryParameter4 != null && (jSONObjectLIZJ = C620250OEi.LIZJ(queryParameter4)) != null) {
                strOptString = jSONObjectLIZJ.optString("source_page");
            } else {
                strOptString = null;
            }
            queryParameter5 = C620250OEi.LIZIZ(strOptString);
        }
        String queryParameter6 = uri.getQueryParameter("enter_method");
        if (queryParameter6 == null) {
            queryParameter6 = C620250OEi.LIZIZ(uri.getQueryParameter("source_method"));
        }
        String queryParameter7 = uri.getQueryParameter("ad_extra_data");
        uri.getQueryParameter("v3_events_additions");
        String queryParameter8 = uri.getQueryParameter("enter_from_merge");
        if (queryParameter8 == null) {
            queryParameter8 = C620250OEi.LIZIZ(uri.getQueryParameter("carrier_source"));
        }
        String queryParameter9 = uri.getQueryParameter("commodity_type");
        String queryParameter10 = uri.getQueryParameter("follow_status");
        String str2 = "0";
        if (queryParameter10 == null) {
            queryParameter10 = "0";
        }
        String queryParameter11 = uri.getQueryParameter("with_sku");
        if (queryParameter11 != null) {
            str2 = queryParameter11;
        }
        String strLIZIZ6 = C620250OEi.LIZIZ(uri.getQueryParameter("from_live"));
        if (strLIZIZ6.length() > 0) {
            str = "live_room";
        } else {
            str = queryParameter5;
        }
        String queryParameter12 = uri.getQueryParameter("entrance_form");
        String str3 = "";
        if (queryParameter12 == null) {
            queryParameter12 = "";
        }
        String queryParameter13 = uri.getQueryParameter("is_float");
        if (queryParameter13 == null) {
            queryParameter13 = "";
        }
        String strLIZIZ7 = C620250OEi.LIZIZ(uri.getQueryParameter("carrier_source"));
        int iLJIILJJIL = C337620D5h.LJIILJJIL(C620250OEi.LIZIZ(uri.getQueryParameter("replay_start_time")), 0);
        if (strLIZIZ6.length() > 0) {
            strLIZIZ7 = C620250OEi.LIZIZ(uri.getQueryParameter("enter_from_merge"));
        }
        String strLIZIZ8 = C620250OEi.LIZIZ(uri.getQueryParameter("enter_scene"));
        try {
            String queryParameter14 = uri.getQueryParameter("model_type");
            if (queryParameter14 != null) {
                numValueOf = Integer.valueOf(Integer.parseInt(queryParameter14));
            } else {
                numValueOf = null;
            }
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pla14.mai.exp10", "con1toridfur", "java/lang/NumberFormatException", ProfileManager.VERSION);
            numValueOf = null;
        }
        int iLJIILJJIL2 = C337620D5h.LJIILJJIL(uri.getQueryParameter("enable_multi_card"), 0);
        if (EComABUtils.replayPreloadEnable() && (queryParameter3 = uri.getQueryParameter("video_data")) != null) {
            try {
                explainPlaybackVideoInfo = (ExplainPlaybackVideoInfo) GsonHelper.get().fromJson(queryParameter3, ExplainPlaybackVideoInfo.class);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.pla14.mai.exp10", "con1toridfur", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e2.toString());
                explainPlaybackVideoInfo = null;
            }
        } else {
            explainPlaybackVideoInfo = null;
        }
        if (EComABUtils.replayPreloadEnable() && ECSettingKeys.getPLAY_BACK_VIDEO_MBR_SWITCH() && (queryParameter2 = uri.getQueryParameter("video_mbr")) != null) {
            try {
                objCreateFailure2 = (ECReplayVideo) GsonHelper.get().fromJson(queryParameter2, ECReplayVideo.class);
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.pla14.mai.exp10", "con1toridfur", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                objCreateFailure2 = null;
            }
            eCReplayVideo = (ECReplayVideo) objCreateFailure2;
        } else {
            eCReplayVideo = null;
        }
        if (EComABUtils.replayPreloadEnable() && ECLiveABUtils.INSTANCE.getECOM_ENABLE_REPLAY_SUBTITLE() && (queryParameter = uri.getQueryParameter("video_subtitle")) != null) {
            try {
                objCreateFailure = (List) GsonHelper.get().fromJson(queryParameter, new TypeToken<List<? extends ExplainReplaySubTitle>>() { // from class: X.0OFq
                }.getType());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.li.liv.pla14.mai.exp10", "con1toridfur", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            list = (List) objCreateFailure;
        } else {
            list = null;
        }
        if (queryParameter4 != null) {
            str3 = queryParameter4;
        }
        return new C620530OFk(new ExplainPlaybackRequest(strLIZIZ, strLIZIZ3, strLIZIZ4, strLIZIZ5, str, str3, C620680OFz.LIZ(), strLIZIZ7, numValueOf, strLIZIZ8, strLIZIZ2, Integer.valueOf(iLJIILJJIL2), Integer.valueOf(ECSettingKeys.getEC_LIVE_REPLAY_REQUEST_PAGE_SIZE()), 1, null), queryParameter7, queryParameter4, new LogExtraData(queryParameter5, queryParameter6, queryParameter8, null, null, strLIZIZ3, queryParameter4, null, null, strLIZIZ8, strLIZIZ7, null), new PlaybackEventExtraData(strLIZIZ4, queryParameter10, str2, queryParameter9, strLIZIZ6, null, null, numValueOf, Integer.valueOf(iLJIILJJIL)), new ExplainPlayBackPDPEntryLogExtra(queryParameter13, queryParameter12), null, explainPlaybackVideoInfo, eCReplayVideo, list, 64);
    }
}
