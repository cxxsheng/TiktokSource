package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ieslivestreamsdk.log.LiveStreamLogService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.log.ILogUploader;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC625720OZj implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ long a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ LiveStreamLogService e;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        JSONObject jSONObjectLIZJ = this.e.LIZJ(this.a);
        if (jSONObjectLIZJ != null) {
            try {
                jSONObjectLIZJ.put("api", this.b);
                jSONObjectLIZJ.put("value", this.c);
                jSONObjectLIZJ.put("event_key", this.d);
                ILogUploader iLogUploader = this.e.h;
                if (iLogUploader != null) {
                    iLogUploader.uploadLog(jSONObjectLIZJ);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.log.LiveStreamLogService$3", "ru", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public RunnableC625720OZj(LiveStreamLogService liveStreamLogService, long j, String str, String str2, String str3) {
        this.e = liveStreamLogService;
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }
}
