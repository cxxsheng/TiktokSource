package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0i6J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233720i6J {
    public final String LIZ;
    public final long LIZIZ;
    public final AtomicBoolean LIZJ;

    public C1233720i6J(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = System.currentTimeMillis();
        this.LIZJ = new AtomicBoolean(false);
    }

    public final void LIZ(boolean z) {
        int i = 1;
        if (this.LIZJ.compareAndSet(false, true)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Scene.SCENE_SERVICE, this.LIZ);
                if (!z) {
                    i = 3;
                }
                jSONObject.put("cache_state", i);
                jSONObject.put("duration", System.currentTimeMillis() - this.LIZIZ);
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("prf_preload_stat", jSONObject, "com.ss.android.ugc.aweme.preload.PreloadReporter", "com.ss.android.ugc.aweme.preload.PreloadReporter", "report", "(Z)V", "0");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pre1.pre143", "r", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
    }
}
