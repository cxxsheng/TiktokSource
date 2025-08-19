package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0r4B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578360r4B {
    public static final InteractivityMonitor.Event LIZ = InteractivityMonitor.Event.CommentUserSendSelfShow;

    @JvmStatic
    public static final void LIZ(long j, long j2, String sendType, String showType) throws JSONException {
        Intrinsics.checkNotNullParameter(sendType, "sendType");
        Intrinsics.checkNotNullParameter(showType, "showType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("send_type", sendType);
        jSONObject.put("show_type", showType);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("use_time", j);
        jSONObject2.put("api_use_time", j2);
        InteractivityMonitor.Event event = LIZ;
        LiveTracingMonitor.LJ(event.getEventName(), event.getEventModule(), jSONObject, jSONObject2, new JSONObject());
    }
}
