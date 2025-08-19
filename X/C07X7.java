package X;

import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.07X7, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07X7 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_STATUS_PANEL_ENTRANCE_CLICK, null, null, null);
        c944660aa5LIZJ.LJFF = true;
        c944660aa5LIZJ.getClass();
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void LIZJ(int i, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_STATUS_PANEL_REQUEST_DATA, null, null, null);
        c944660aa5LIZJ.LJ = jsonObject;
        c944660aa5LIZJ.LJFF = true;
        c944660aa5LIZJ.LJIILIIL(i);
        c944660aa5LIZJ.getClass();
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void LIZIZ(String tabKey, String content, JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(tabKey, "tabKey");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_STATUS_PANEL_BIZ_MSG, null, null, null);
        jsonObject.put("tab_key", tabKey);
        jsonObject.put(MiPushMessage.KEY_CONTENT, content);
        c944660aa5LIZJ.LJ = jsonObject;
        c944660aa5LIZJ.LJFF = true;
        c944660aa5LIZJ.getClass();
        c944660aa5LIZJ.LIZ().LIZ();
    }
}
