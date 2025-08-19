package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Request;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0jdM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292650jdM {
    public static ArrayList<Integer> LIZLLL;
    public static final C1292650jdM LIZ = new C1292650jdM();
    public static final Gson LIZIZ = new Gson();
    public static final String LIZJ = "api_error_full_log";
    public static final ArrayList<String> LJ = CollectionsKt__CollectionsKt.arrayListOf("/service/1/update_token/", "/aweme/v1/aweme/detail/", "/aweme/v1/user/", "/aweme/v1/abtest/param/", "/aweme/v1/commerce/settings", "/aweme/v1/feed/", "/aweme/v1/settings/", "/aweme/v1/story/", "/aweme/v1/user/settings/", "/aweme/v1/im/cloud/token/", "/aweme/v1/upload/contacts/", "/aweme/v1/aweme/post/", "/aweme/v1/poi/search/", "/aweme/v1/user/", "/aweme/v1/commit/follow/user/", "/aweme/v1/multi/aweme/detail/", "/aweme/v1/comment/publish/", "/aweme/v1/general/search/", "/passport/user/logout/", "/aweme/v1/commit/item/digg/", "/aweme/v1/poi/vertical/aweme/", "/user/mobile/reset_password/", "/passport/auth/login/", "/aweme/v1/create/aweme/", "/aweme/v1/recommend/user/", "/aweme/v2/comment/list/", "/passport/mobile/login/", "/aweme/v1/user/follower/list/", "/aweme/v1/notice/count/", "/aweme/v1/friend/feed/", "/aweme/v1/aweme/stats/", "/aweme/v1/hot/search/list/", "/aweme/v1/recommend/challenge/");

    public static void LIZ(Request request, Exception ex) {
        ArrayList<Integer> arrayList;
        String message;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(ex, "ex");
        if (LIZLLL == null) {
            synchronized (LIZ) {
                arrayList = LIZLLL;
                if (arrayList == null) {
                    LIZLLL = new ArrayList<>();
                    Iterator<String> it = LJ.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        ArrayList<Integer> arrayList2 = LIZLLL;
                        Intrinsics.checkNotNull(arrayList2);
                        arrayList2.add(Integer.valueOf(next.hashCode()));
                    }
                    arrayList = LIZLLL;
                }
            }
        } else {
            arrayList = LIZLLL;
        }
        int iHashCode = request.getPath().hashCode();
        if (arrayList != null && arrayList.contains(Integer.valueOf(iHashCode))) {
            try {
                if (ex instanceof HttpResponseException) {
                    message = "status_code=" + ((HttpResponseException) ex).getStatusCode() + ",message=" + ex.getMessage();
                } else if (ex instanceof CronetIOException) {
                    message = "status_code=" + ((CronetIOException) ex).getStatusCode() + ",message=" + ex.getMessage() + ",traceCode=" + ((CronetIOException) ex).traceCode + ",requestLog=" + ((CronetIOException) ex).getRequestLog() + ",requestInfo=" + LIZIZ.toJson(((CronetIOException) ex).getRequestInfo());
                } else {
                    message = ex.getMessage();
                }
                if (message == null) {
                    message = "";
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, request.getPath());
                jSONObject.put("response", message);
                TerminalMonitor.monitorCommonLog(LIZJ, "", jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mon.api31", "mo", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }
}
