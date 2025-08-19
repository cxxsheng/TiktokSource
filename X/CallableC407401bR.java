package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01bR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class CallableC407401bR<V> implements Callable {
    public final /* synthetic */ int a;

    public CallableC407401bR(int i) {
        this.a = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_success", 0);
            jSONObject.put("errorCode", this.a);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("cache_video_request_response", jSONObject, "com.ss.android.ugc.aweme.feed.cache.loader.VideoLoader", "com.ss.android.ugc.aweme.feed.cache.loader.VideoLoader$statVideoResponseError$1", "call", "()Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.loa.VideoLoader$statVideoResponseError$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }
}
