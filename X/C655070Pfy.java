package X;

import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.0Pfy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C655070Pfy {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(int i, long j) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("eventName", "event_song_download_progress_update");
        jSONObject.put("songId", j);
        jSONObject.put("progress", i);
        ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).sendEventToAllJsBridges("H5_webcastNotification", jSONObject);
    }
}
