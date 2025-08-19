package X;

import X.C19862812gp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12gp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19862812gp<T extends C19862812gp<T>> {
    public final String LIZ = "long_video_page_monitor";
    public final HashMap<String, Object> LIZIZ = new HashMap<>();
    public long LIZJ = -1;

    public void LIZIZ() {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, Object> entry : this.LIZIZ.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3(this.LIZ, jSONObject, "com.ss.android.ugc.aweme.ml.video.performance.BaseLVideoEvent", "com.ss.android.ugc.aweme.ml.video.performance.BaseLVideoEvent", "post", "()V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.pe.bas214", "po", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Object LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZIZ.get(key);
    }

    public final void LIZJ(long j) {
        LIZ(Long.valueOf(j - this.LIZJ), "total_cost");
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.ml.video.performance.BaseLVideoEvent");
    }

    public final void LIZLLL(long j) {
        LIZ(Long.valueOf(j - this.LIZJ), "ui_duration");
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.ml.video.performance.BaseLVideoEvent");
    }

    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj instanceof String) {
            if (((CharSequence) obj).length() > 0) {
                this.LIZIZ.put(key, obj);
            }
        } else if (obj != null) {
            this.LIZIZ.put(key, obj);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.ml.video.performance.BaseLVideoEvent");
    }
}
