package X;

import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16s8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20952116s8 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final InterfaceC20901816k1 LIZ;

    public C20952116s8(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }

    public final void LIZIZ(int i, String str, String str2, Map map) {
        InterfaceC20945216r1 interfaceC20945216r1LLFII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event: ");
        sb.append(str);
        sb.append(" params=");
        sb.append(map);
        C20878916gK.LJ("PrecisionMatchMonitor", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject(new HashMap(map));
        HashMap map2 = new HashMap();
        map2.put("android_event_key", str);
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (interfaceC20945216r1LLFII = interfaceC20901816k1.LLFII()) != null) {
            interfaceC20945216r1LLFII.LIZJ(str, LiveTracingMonitorKt.EventModule.PK, i, str2, map2, jSONObject, null, null);
        }
    }

    public final void LIZ(int i, long j, int i2, String flexActivityId, long j2, Throwable th, String reqSrc) {
        int errorCode;
        String errorMsg;
        ApiServerException apiServerException;
        ApiException apiException;
        Intrinsics.checkNotNullParameter(flexActivityId, "flexActivityId");
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("response_type", Integer.valueOf(i));
        linkedHashMap.put("precision_match_id", Long.valueOf(j));
        linkedHashMap.put("source", Integer.valueOf(i2));
        linkedHashMap.put("flex_activity_id", flexActivityId);
        linkedHashMap.put("not_disturb", Long.valueOf(j2));
        linkedHashMap.put("request_source", reqSrc);
        boolean z = th instanceof ApiServerException;
        if (z && (apiException = (ApiException) th) != null) {
            errorCode = apiException.getErrorCode();
        } else {
            errorCode = 0;
        }
        if (!z || (apiServerException = (ApiServerException) th) == null || (errorMsg = apiServerException.getErrorMsg()) == null) {
            errorMsg = "";
        }
        LIZIZ(errorCode, "precision_match_reply", errorMsg, linkedHashMap);
    }
}
