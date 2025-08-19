package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.ILiveCoreService;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mxx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420740mxx extends BaseStatefulMethod<JSONObject, Object> {
    public static final Map<String, LiveTracingMonitor.EventModule> a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    static {
        HashMap map = new HashMap();
        a = map;
        map.put("ttlive_real_name", LiveTracingMonitor.EventModule.REAL_NAME);
        map.put("ttlive_activity", LiveTracingMonitor.EventModule.ACTIVITY);
        map.put("cooperation_partner", LiveTracingMonitor.EventModule.GAME_PROMOTE);
        map.put("subscribe_vip", LiveTracingMonitor.EventModule.SUBSCRIBE_VIP);
        map.put("paid_linkmic", LiveTracingMonitor.EventModule.PAID_LINK_MIC);
        LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.PREDICTOR_PLAYING;
        map.put(eventModule.getName(), eventModule);
        LiveTracingMonitor.EventModule eventModule2 = LiveTracingMonitor.EventModule.EXCHANGE;
        map.put(eventModule2.getName(), eventModule2);
        map.put("team_fight", LiveTracingMonitor.EventModule.TEAM_FIGHT);
        map.put("room_battle", LiveTracingMonitor.EventModule.ROOM_BATTLE);
        map.put("guest_battle", LiveTracingMonitor.EventModule.GUEST_BATTLE);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext callContext) throws JSONException {
        LiveTracingMonitor.EventModule eventModule;
        LiveTracingMonitor.EventType[] eventTypeArrValues;
        JSONObject jSONObject2 = jSONObject;
        String string = JSONObjectProtectorUtils.getString(jSONObject2, "serviceName");
        String string2 = JSONObjectProtectorUtils.getString(jSONObject2, "event_module");
        JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "category");
        JSONObject jSONObject4 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, MiPushMessage.KEY_EXTRA);
        String string3 = JSONObjectProtectorUtils.getString(jSONObject2, "event_type");
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
            HashMap map = (HashMap) a;
            if (map.containsKey(string2) && (eventModule = (LiveTracingMonitor.EventModule) map.get(string2)) != null) {
                if (!TextUtils.isEmpty(string3) && (eventTypeArrValues = LiveTracingMonitor.EventType.values()) != null && eventTypeArrValues.length != 0) {
                    for (LiveTracingMonitor.EventType eventType : eventTypeArrValues) {
                        if (eventType.getName().equals(string3)) {
                            ILiveCoreService iLiveCoreService = (ILiveCoreService) ServiceManager.getService(ILiveCoreService.class);
                            if (TextUtils.equals(string2, "ttlive_real_name") && iLiveCoreService.realNameUseTracePlatform() && C914880Zo3.LIZ()) {
                                iLiveCoreService.reportUseTrace(string, jSONObject3, null, jSONObject4);
                            } else {
                                LiveTracingMonitor.LIZLLL(string, eventModule, eventType, jSONObject3, null, jSONObject4);
                            }
                            finishWithSuccess();
                            return;
                        }
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("请求参数错误，eventType = ");
                sb.append(string3);
                sb.append(" 类型未在客户端注册");
                finishWithFailure(new Throwable(StringBuilderCache.release(sb)));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("请求参数错误，eventModule = ");
            sb2.append(string2);
            sb2.append("类型未在客户端注册");
            finishWithFailure(new Throwable(StringBuilderCache.release(sb2)));
            return;
        }
        finishWithFailure(new Throwable("请求参数错误，serviceName is null  or eventModule is null"));
    }
}
