package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01bQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class CallableC407301bQ<V> implements Callable {
    public static final CallableC407301bQ<V> a = new CallableC407301bQ<>();

    @Override // java.util.concurrent.Callable
    public final Object call() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_success", 1);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("cache_video_request_response", jSONObject, "com.ss.android.ugc.aweme.feed.cache.loader.VideoLoader", "com.ss.android.ugc.aweme.feed.cache.loader.VideoLoader$statVideoResponseSuccess$1", "call", "()Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.loa.VideoLoader$statVideoResponseSuccess$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }
}
