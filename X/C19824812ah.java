package X;

import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.event.BdpAppEventReportRules;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.service.plug.event.applog.timeline.BizPathModel;
import com.bytedance.bdp.service.plug.event.applog.timeline.BizPathTimeline;
import com.bytedance.bdp.serviceapi.defaults.event.BdpEventService;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.GlobalEventCallback;
import com.ss.android.common.applog.TeaAgent;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12ah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19824812ah implements BdpEventService {
    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpEventService
    public final String getUserId() {
        return AppLog.getUserId();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpEventService
    public final void registerGlobalEventCallback(final BdpEventService.AppLogEventCallback appLogEventCallback) {
        TeaAgent.registerGlobalEventCallback(new GlobalEventCallback() { // from class: X.12al
            @Override // com.ss.android.common.applog.GlobalEventCallback
            public void onEvent(String str, String str2, String str3, long j, long j2, boolean z, String str4) {
                appLogEventCallback.onEvent(str2, str4);
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpEventService
    public final boolean canSendEventV3(String str, JSONObject jSONObject) {
        return BdpAppEventReportRules.check(str, jSONObject);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpEventService
    public final void bizPathTimeline(final String str, final JSONObject jSONObject) {
        BdpPool.runOnAsyncIfMain(new Runnable() { // from class: X.02FI
            @Override // java.lang.Runnable
            public final void run() {
                String eventName = str;
                JSONObject jSONObject2 = jSONObject;
                synchronized (BizPathTimeline.LIZ) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    if (((Boolean) BizPathTimeline.LIZJ.getValue()).booleanValue() && C02FK.LJ(eventName, jSONObject2)) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        Set<Map.Entry> setEntrySet = C02FK.LIZ().entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet, "bizPathConfigs.entries");
                        for (Map.Entry entry : setEntrySet) {
                            Object key = entry.getKey();
                            Intrinsics.checkNotNullExpressionValue(key, "it.key");
                            String str2 = (String) key;
                            HashMap<String, C02FM> map = BizPathTimeline.LIZIZ;
                            if (!map.containsKey(str2)) {
                                Object value = entry.getValue();
                                Intrinsics.checkNotNullExpressionValue(value, "it.value");
                                map.put(str2, new C02FM(str2, (BizPathModel) value));
                            }
                            C02FM c02fm = map.get(str2);
                            if (c02fm != null) {
                                c02fm.LIZIZ();
                                c02fm.LIZJ(new C02FJ(eventName, jSONObject2, jElapsedRealtime));
                            }
                        }
                    } else {
                        BdpLogger.d("BizPathTimeline", "isEnable = false");
                    }
                }
            }
        });
    }
}
