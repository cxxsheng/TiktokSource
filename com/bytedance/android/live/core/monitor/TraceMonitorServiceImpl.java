package com.bytedance.android.live.core.monitor;

import X.C929660aBt;
import X.C929670aBu;
import X.InterfaceC939760aSB;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.livetrace.ILiveCloudGameTraceMonitor;
import com.bytedance.android.livesdkapi.livetrace.ILiveGameTraceMonitor;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class TraceMonitorServiceImpl implements InterfaceC939760aSB {
    public TraceMonitorServiceImpl() {
        ServiceManager.registerService(InterfaceC939760aSB.class, this);
    }

    @Override // X.InterfaceC939760aSB
    public void reportTraceEvent(String eventType, String businessType, String str, String str2, String str3, String str4, String str5, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) throws JSONException {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        ILiveCloudGameTraceMonitor cloudGameTraceMonitor;
        ILiveGameTraceMonitor gameTraceMonitor;
        String string;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        HashMap map = new HashMap();
        if (jSONObject != null) {
            JSONArray jSONArrayNames = jSONObject.names();
            if (jSONArrayNames == null) {
                jSONArrayNames = new JSONArray();
            }
            int length = jSONArrayNames.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArrayNames.get(i);
                if (obj != null && (string = obj.toString()) != null) {
                    map.put(string, jSONObject.opt(string));
                }
            }
        }
        String str6 = "";
        if (Intrinsics.areEqual(str, "webcast_client_game_promote")) {
            IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
            if (liveService != null && (gameTraceMonitor = liveService.getGameTraceMonitor()) != null) {
                if (str4 != null) {
                    str6 = str4;
                }
                gameTraceMonitor.reportTraceEvent(businessType, eventType, str6, str5, str3, null, jSONObject2, jSONObject4, jSONObject3);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(str, "webcast_client_game")) {
            IMiddlewareLiveService liveService2 = TTLiveServiceMiddleware.getLiveService();
            if (liveService2 == null || (cloudGameTraceMonitor = liveService2.getCloudGameTraceMonitor()) == null) {
                return;
            }
            if (str4 != null) {
                str6 = str4;
            }
            cloudGameTraceMonitor.reportTraceEvent(businessType, eventType, str6, str5, str3, map, jSONObject2, jSONObject4, jSONObject3);
            return;
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) != null) {
            str6 = currentUserIdStr;
        }
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ(eventType, businessType);
        c929660aBtLIZ.LJ = str;
        c929660aBtLIZ.LJII = str2;
        c929660aBtLIZ.LJI = str3;
        c929660aBtLIZ.LJIIIIZZ = str6;
        c929660aBtLIZ.LJIIJJI = map;
        c929660aBtLIZ.LJFF = str4;
        c929660aBtLIZ.LIZJ = str5;
        TraceMonitor.LJI(c929660aBtLIZ.LIZ(), jSONObject2, jSONObject4, jSONObject3);
    }
}
