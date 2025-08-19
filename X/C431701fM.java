package X;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01fM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C431701fM {
    public final C01JW LIZ;
    public final HashMap<String, String> LIZIZ;
    public long LIZJ;
    public final long LIZLLL;

    public final void LIZ() {
        final HashMap map = new HashMap();
        map.putAll(this.LIZIZ);
        Task.call(new Callable() { // from class: X.01ao
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    Set<String> setKeySet = map.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    HashMap<String, String> map2 = map;
                    for (String str : setKeySet) {
                        jSONObject.putOpt(str, map2.get(str));
                    }
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("awe_search_play_experience_events", jSONObject, "com.ss.android.ugc.aweme.discover.metrics.video.SearchVideoPlayExperienceEvent", "com.ss.android.ugc.aweme.discover.metrics.video.SearchVideoPlayExperienceEvent$end$1", "call", "()Ljava/lang/Integer;", "0");
                    jSONObject.toString();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceEvent$end$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    e.toString();
                }
                return 0;
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
    }

    public C431701fM(C01JW eventKey) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        this.LIZ = eventKey;
        this.LIZIZ = new HashMap<>();
        this.LIZLLL = System.currentTimeMillis();
    }
}
