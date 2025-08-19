package X;

import com.bytedance.apm.ApmAgent;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggAction;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14A9, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14A9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z, DiggAction action, String enterFrom, String host) {
        String str;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(host, "host");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", !z ? 1 : 0);
        jSONObject.put("enter_from", enterFrom);
        jSONObject.put("business_scene", host);
        if (action == DiggAction.DIGG) {
            str = "like";
        } else {
            str = "cancel_like";
        }
        jSONObject.put("action", str);
        ApmAgent.monitorEvent("component_likes", jSONObject, null, null);
    }
}
