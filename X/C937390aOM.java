package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.IMonitor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aOM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937390aOM implements IMonitor {
    public static String LIZ(String str) {
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "ttlive", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ttlive_");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMonitor
    public final void monitorException(String message, Throwable th) {
        InterfaceC936960aNf interfaceC936960aNf;
        Intrinsics.checkNotNullParameter(message, "message");
        if (th != null && (interfaceC936960aNf = (InterfaceC936960aNf) C937400aON.LIZ(InterfaceC936960aNf.class)) != null) {
            interfaceC936960aNf.ensureNotReachHere(th, message);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMonitor
    public final void monitor(String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        String strLIZ = LIZ(serviceName);
        LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.LIVE_MESSAGE;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        LiveTracingMonitor.LJ(strLIZ, eventModule, jSONObject, jSONObject2, jSONObject3);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMonitor
    public final void monitorLatency(String serviceName, long j, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        JSONObject jSONObject4 = jSONObject3;
        JSONObject jSONObject5 = jSONObject2;
        JSONObject jSONObject6 = jSONObject;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        String strLIZ = LIZ(serviceName);
        LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.LIVE_MESSAGE;
        if (jSONObject6 == null) {
            jSONObject6 = new JSONObject();
        }
        if (jSONObject5 == null) {
            jSONObject5 = new JSONObject();
        }
        if (jSONObject4 == null) {
            jSONObject4 = new JSONObject();
        }
        LiveTracingMonitor.LJIIIZ(strLIZ, eventModule, j, jSONObject6, jSONObject5, jSONObject4);
    }
}
