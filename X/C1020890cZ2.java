package X;

import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.api.FeedFetchErrorException;
import com.ss.android.ugc.aweme.feed.helper.FeedRequestEventData;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.presenter.FeedErrorList;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0cZ2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020890cZ2 {
    public static final C1020890cZ2 LIZ = new C1020890cZ2();

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZ(C1020750cYo c1020750cYo) {
        String imprId;
        boolean z;
        LogPbBean logPb;
        FeedItemList feedItemList = (FeedItemList) c1020750cYo.LIZ;
        String strOptString = null;
        if (feedItemList != null && (logPb = feedItemList.getLogPb()) != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = null;
        }
        try {
            Exception exc = c1020750cYo.LIZIZ;
            boolean z2 = false;
            if (imprId != null && !StringsKt__StringsKt.isBlank(imprId)) {
                z = false;
            } else {
                z = true;
            }
            if (z && exc != null) {
                if (exc instanceof ApiServerException) {
                    String response = ((ApiServerException) exc).getResponse();
                    if (response != null) {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(response).optJSONObject("log_pb");
                        if (jSONObjectOptJSONObject != null) {
                            strOptString = jSONObjectOptJSONObject.optString("impr_id");
                        }
                        if (strOptString == null || strOptString.length() == 0) {
                            z2 = true;
                        }
                        if (!z2) {
                            imprId = strOptString;
                        }
                    }
                } else if (exc instanceof FeedFetchErrorException) {
                    imprId = ((FeedFetchErrorException) exc).traceLogID;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pre.fee211", "getLogPBFromResponse", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (imprId == null) {
            return "";
        }
        return imprId;
    }

    @JvmStatic
    public static final void LIZIZ(int i, String errorType, String errorMsg, C1020750cYo<FeedItemList> response) {
        String simpleName;
        String message;
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(response, "response");
        FeedRequestEventData.Companion.getClass();
        FeedRequestEventData feedRequestEventDataLIZ = C1020680cYh.LIZ(response);
        String strLIZ = null;
        if (feedRequestEventDataLIZ == null) {
            C1240930iHw.LIZIZ.error("FeedFetchModelMonitor", "monitorError error requestEventData is null", null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        Exception exc = response.LIZIZ;
        if (exc != null && (message = exc.getMessage()) != null) {
            strLIZ = StringExtKt.LIZ(CameraPositionSearchWaitTime.DEFAULT, message);
        }
        sb.append(strLIZ);
        sb.append('\n');
        Exception exc2 = response.LIZIZ;
        Intrinsics.checkNotNull(exc2);
        sb.append(StringExtKt.LIZ(800, Log.getStackTraceString(exc2)));
        String strRelease = StringBuilderCache.release(sb);
        HashMap<String, String> extraMap = feedRequestEventDataLIZ.toExtraMap();
        extraMap.put("exception_msg", strRelease);
        Exception exc3 = response.LIZIZ;
        if (exc3 != null) {
            simpleName = exc3.getClass().getSimpleName();
        } else {
            simpleName = "";
        }
        extraMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, simpleName);
        FeedErrorList feedErrorList = C1023220ccn.LIZ;
        LIZ.getClass();
        C1023220ccn.LIZ(i, errorType, -1, errorMsg, LIZ(response), null, null, 224);
    }
}
