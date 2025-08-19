package X;

import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ug.Log;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LVTBaseResponse;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntFeedItemInfo;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntRecommendFeedResp;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntTheaterResp;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.09Hf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2388009Hf {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(EntTheaterResp entTheaterResp) {
        List<EntTheaterBlockStruct> blockList;
        if (entTheaterResp != null && (blockList = entTheaterResp.getBlockList()) != null && !blockList.isEmpty()) {
            if (entTheaterResp.status_code == 0) {
                return 0;
            }
            return 30003;
        }
        return 30001;
    }

    public static int LIZJ(Throwable th) {
        if (th instanceof ApiException) {
            return 2;
        }
        if (!(th instanceof CronetIOException) && !(th instanceof HttpResponseException)) {
            if (th instanceof NetworkNotAvailabeException) {
                return 5;
            }
            return 3;
        }
        return 1;
    }

    public static String LIZLLL(Throwable th) {
        Object rawResponse;
        BaseResponse baseResponse;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        ApiServerException apiServerException;
        if ((th instanceof ApiServerException) && (apiServerException = (ApiServerException) th) != null) {
            rawResponse = apiServerException.getRawResponse();
        } else {
            rawResponse = null;
        }
        if (!(rawResponse instanceof BaseResponse) || (baseResponse = (BaseResponse) rawResponse) == null || (serverTimeExtra = baseResponse.extra) == null) {
            return null;
        }
        return serverTimeExtra.logid;
    }

    public static int LJIIIZ(EntRecommendFeedResp entRecommendFeedResp) {
        List<EntFeedItemInfo> list;
        if (entRecommendFeedResp != null && (list = entRecommendFeedResp.getList()) != null && !list.isEmpty()) {
            if (entRecommendFeedResp.status_code == 0) {
                return 0;
            }
            return 30003;
        }
        return 30001;
    }

    public static int LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return 0;
        }
        C2388209Hh.LIZ.getClass();
        JSONArray jSONArrayLJ = C2388209Hh.LJ(jSONObject, "block_list");
        if (jSONArrayLJ != null && !C410370FwG.LIZ(BtmExtKt.toList(jSONArrayLJ))) {
            if (C2388209Hh.LIZLLL(jSONObject, "status_code") == 0) {
                return 0;
            }
            return 30003;
        }
        return 30001;
    }

    public static int LJIIIIZZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return 0;
        }
        C2388209Hh.LIZ.getClass();
        JSONArray jSONArrayLJ = C2388209Hh.LJ(jSONObject, "item_list");
        if (jSONArrayLJ != null && !C410370FwG.LIZ(BtmExtKt.toList(jSONArrayLJ))) {
            if (C2388209Hh.LIZLLL(jSONObject, "status_code") == 0) {
                return 0;
            }
            return 30003;
        }
        return 30001;
    }

    public static void LJ(String service, LVTBaseResponse lVTBaseResponse, long j, int i, JSONObject extra) {
        String imprId;
        Integer numValueOf;
        int i2;
        LogPbBean logPB;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Integer numValueOf2 = null;
        if (lVTBaseResponse != null && (logPB = lVTBaseResponse.getLogPB()) != null) {
            imprId = logPB.getImprId();
        } else {
            imprId = null;
        }
        extra.put("impr_id", imprId);
        if (lVTBaseResponse != null) {
            numValueOf = Integer.valueOf(lVTBaseResponse.status_code);
        } else {
            numValueOf = null;
        }
        extra.put("status_code", numValueOf);
        extra.put("duration", j);
        extra.put("fetch_type", i);
        if (lVTBaseResponse != null) {
            numValueOf2 = Integer.valueOf(lVTBaseResponse.getDataCount());
        }
        extra.put("count", numValueOf2);
        if (lVTBaseResponse != null && lVTBaseResponse.status_code == 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        TerminalMonitor.monitorStatusRate(service, i2 ^ 1, extra);
    }

    public static void LJII(JSONObject jSONObject, int i, int i2, long j, Throwable th) {
        String message;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("status", i);
            jSONObject2.put("load_type", i2);
            jSONObject2.put(PushMessageHelper.ERROR_TYPE, LIZJ(th));
            jSONObject2.put("error_code", LJIIIIZZ(jSONObject));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("duration", j);
            JSONObject jSONObject4 = new JSONObject();
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            jSONObject4.put("error_desc", message);
            Log.i("theater_monitor", "monitorRecommendV2Api :" + jSONObject2 + ", " + jSONObject3 + ", " + jSONObject4);
            ApmAgent.monitorEvent("theater_feed_monitor", jSONObject2, jSONObject3, jSONObject4);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.lv.th.mon25", "monitorRecommendV2DynamicApi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public static void LJI(EntRecommendFeedResp entRecommendFeedResp, int i, int i2, long j, Throwable th) {
        String message;
        String strLIZLLL;
        LogPbBean logPB;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", i);
            jSONObject.put("load_type", i2);
            jSONObject.put(PushMessageHelper.ERROR_TYPE, LIZJ(th));
            jSONObject.put("error_code", LJIIIZ(entRecommendFeedResp));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("duration", j);
            JSONObject jSONObject3 = new JSONObject();
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            jSONObject3.put("error_desc", message);
            if (entRecommendFeedResp == null || (logPB = entRecommendFeedResp.getLogPB()) == null || (strLIZLLL = logPB.getImprId()) == null) {
                strLIZLLL = LIZLLL(th);
            }
            jSONObject3.put("log_id", strLIZLLL);
            Log.i("theater_monitor", "monitorRecommendV2Api :" + jSONObject + ", " + jSONObject2 + ", " + jSONObject3);
            ApmAgent.monitorEvent("theater_feed_monitor", jSONObject, jSONObject2, jSONObject3);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.lv.th.mon25", "monitorRecommendV2Api", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
