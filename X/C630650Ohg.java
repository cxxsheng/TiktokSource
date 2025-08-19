package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ohg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C630650Ohg {
    public static final void LIZ(float f, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectPut = jSONObject.put("event_key", "setMicVolume").put(MiPushCommandMessage.KEY_REASON, reason);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("volume=");
        sb.append(f);
        jSONObjectPut.put("msg", StringBuilderCache.release(sb));
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            iInteractService.onLiveCoreAVLinkLogMonitor(LiveTracingMonitor.EventType.SDK_INTERFACE_CALL.getName(), "setMicVolume", jSONObject);
        }
    }
}
