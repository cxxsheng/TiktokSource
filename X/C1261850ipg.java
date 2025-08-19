package X;

import com.bytedance.apm6.foundation.context.ApmContext;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ipg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261850ipg {
    public static final C1261850ipg LIZJ = new C1261850ipg();
    public final Map<String, Object> LIZ = new LinkedHashMap();
    public InterfaceC1261840ipf LIZIZ;

    public final void LIZIZ(C1261800ipb config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ((LinkedHashMap) this.LIZ).clear();
        Map<String, Object> map = this.LIZ;
        map.put("launch_timestamp", Long.valueOf(config.LJFF));
        map.put("build_timestamp", Long.valueOf(config.LIZIZ));
        if (ApmContext.getAppVersion() != null) {
            String appVersion = ApmContext.getAppVersion();
            Intrinsics.checkNotNullExpressionValue(appVersion, "getAppVersion()");
            map.put(Constants.EXTRA_KEY_APP_VERSION, appVersion);
            map.put("version_code", Integer.valueOf(ApmContext.LJII()));
            map.put("update_version_code", Integer.valueOf(ApmContext.getUpdateVersionCode()));
        }
        InterfaceC1261840ipf interfaceC1261840ipf = config.LJIIIIZZ;
        if (interfaceC1261840ipf != null) {
            Intrinsics.checkNotNull(interfaceC1261840ipf);
            this.LIZIZ = interfaceC1261840ipf;
        }
    }

    public final void LIZ(String eventName, JSONObject params) {
        InterfaceC1261860iph interfaceC1261860iph;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        for (Map.Entry entry : ((LinkedHashMap) this.LIZ).entrySet()) {
            params.put((String) entry.getKey(), entry.getValue());
        }
        C1261800ipb c1261800ipb = C1262610iqu.LIZIZ.LIZ;
        if (c1261800ipb != null && (interfaceC1261860iph = c1261800ipb.LJIIJ) != null) {
            String activityName = interfaceC1261860iph.getActivityName();
            String str = "";
            if (activityName == null) {
                activityName = "";
            }
            params.put("page_activity", activityName);
            String strLIZ = interfaceC1261860iph.LIZ();
            if (strLIZ != null) {
                str = strLIZ;
            }
            params.put("page_fragment", str);
        }
        params.put("report_timestamp", System.currentTimeMillis());
        InterfaceC1261840ipf interfaceC1261840ipf = this.LIZIZ;
        if (interfaceC1261840ipf != null) {
            interfaceC1261840ipf.onEvent(eventName, params);
        }
    }
}
