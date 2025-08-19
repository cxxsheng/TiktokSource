package X;

import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.middlelayer.alog.ILiveALogService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.livetrace.ILiveCloudGameTraceMonitor;
import com.bytedance.android.livesdkapi.livetrace.ILiveGameTraceMonitor;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aSC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939770aSC extends AbstractC939800aSF<C939780aSD, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public final JSONObject LJIIIIZZ(JsonObject jsonObject) {
        Object objCreateFailure;
        Object obj = null;
        if (jsonObject == null) {
            return null;
        }
        try {
            objCreateFailure = FastJSONObject.LIZIZ(jsonObject);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.j.met1.liv601", "tjsonob", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (JSONObject) obj;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws JSONException {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        ILiveCloudGameTraceMonitor cloudGameTraceMonitor;
        ILiveGameTraceMonitor gameTraceMonitor;
        String string;
        C939780aSD params = (C939780aSD) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZLLL = params.LIZLLL();
        String strLIZIZ = params.LIZIZ();
        if (strLIZLLL != null && strLIZLLL.length() != 0 && strLIZIZ != null && strLIZIZ.length() != 0) {
            String strLJIIIIZZ = params.LJIIIIZZ();
            String strLIZ = params.LIZ();
            String strLJII = params.LJII();
            String strLJIIJ = params.LJIIJ();
            String strLJIIIZ = params.LJIIIZ();
            JSONObject jSONObjectLJIIIIZZ = LJIIIIZZ(params.LIZJ());
            JSONObject jSONObjectLJIIIIZZ2 = LJIIIIZZ(params.LJ());
            JSONObject jSONObjectLJIIIIZZ3 = LJIIIIZZ(params.LJI());
            JSONObject jSONObjectLJIIIIZZ4 = LJIIIIZZ(params.LJFF());
            HashMap map = new HashMap();
            if (jSONObjectLJIIIIZZ4 != null) {
                JSONArray jSONArrayNames = jSONObjectLJIIIIZZ4.names();
                int length = jSONArrayNames.length();
                for (int i = 0; i < length; i++) {
                    Object obj2 = jSONArrayNames.get(i);
                    if (obj2 != null && (string = obj2.toString()) != null) {
                        map.put(string, jSONObjectLJIIIIZZ4.opt(string));
                    }
                }
            }
            String str = "";
            if (Intrinsics.areEqual(strLJII, "webcast_client_game_promote")) {
                IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
                if (liveService != null && (gameTraceMonitor = liveService.getGameTraceMonitor()) != null) {
                    if (strLJIIIZ != null) {
                        str = strLJIIIZ;
                    }
                    gameTraceMonitor.reportTraceEvent(strLIZIZ, strLIZLLL, str, strLJIIJ, strLJIIIIZZ, null, jSONObjectLJIIIIZZ, jSONObjectLJIIIIZZ3, jSONObjectLJIIIIZZ2);
                }
            } else if (Intrinsics.areEqual(strLJII, "webcast_client_game")) {
                IMiddlewareLiveService liveService2 = TTLiveServiceMiddleware.getLiveService();
                if (liveService2 != null && (cloudGameTraceMonitor = liveService2.getCloudGameTraceMonitor()) != null) {
                    if (strLJIIIZ != null) {
                        str = strLJIIIZ;
                    }
                    cloudGameTraceMonitor.reportTraceEvent(strLIZIZ, strLIZLLL, str, strLJIIJ, strLJIIIIZZ, map, jSONObjectLJIIIIZZ, jSONObjectLJIIIIZZ3, jSONObjectLJIIIIZZ2);
                }
            } else {
                C929660aBt c929660aBtLIZ = C929670aBu.LIZ(strLIZLLL, strLIZIZ);
                c929660aBtLIZ.LJ = strLJII;
                c929660aBtLIZ.LJII = strLIZ;
                c929660aBtLIZ.LJI = strLJIIIIZZ;
                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) != null) {
                    str = currentUserIdStr;
                }
                c929660aBtLIZ.LJIIIIZZ = str;
                c929660aBtLIZ.LJIIJJI = map;
                c929660aBtLIZ.LJFF = strLJIIIZ;
                c929660aBtLIZ.LIZJ = strLJIIJ;
                TraceMonitor.LJI(c929660aBtLIZ.LIZ(), jSONObjectLJIIIIZZ, jSONObjectLJIIIIZZ3, jSONObjectLJIIIIZZ2);
            }
            finishWithSuccess();
            return;
        }
        ILiveALogService iLiveALogServiceLJFF = C936980aNh.LJFF();
        if (iLiveALogServiceLJFF != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke failed; params=");
            sb.append(params);
            iLiveALogServiceLJFF.i("LiveTraceMethod", StringBuilderCache.release(sb));
        }
        finishWithFailure(new Throwable("请求参数错误"));
    }
}
