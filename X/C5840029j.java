package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ColdCacheLaunchOptAB;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.029j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5840029j {
    @JvmStatic
    public static final void LIZ(final String aid, final long j, final C5844029n result) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(result, "result");
        if (!C5836029f.LIZIZ.LIZIZ()) {
            return;
        }
        ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.029p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str;
                JSONObject jSONObject = new JSONObject();
                String str2 = aid;
                long j2 = j;
                C5844029n c5844029n = result;
                jSONObject.put("aid", str2);
                if (ColdCacheLaunchOptAB.LIZLLL(1) && (ColdCacheLaunchOptAB.LIZJ().LIZLLL() & 196608) > 0 && (str = C1238790iEU.LIZLLL) != null) {
                    jSONObject.put("cache_aid", str);
                }
                jSONObject.put("duration", j2);
                jSONObject.put("label", c5844029n.LIZ);
                jSONObject.put("ln_playtime", Float.valueOf(c5844029n.LIZIZ));
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("launch_cache_video_evaluate_playtime", jSONObject, "com.ss.android.ugc.aweme.utils.PlaytimeEvaluatorEventHelper", "com.ss.android.ugc.aweme.utils.PlaytimeEvaluatorEventHelper$onReport$1", "run", "()V", "0");
            }
        });
    }
}
