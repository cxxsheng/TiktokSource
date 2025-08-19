package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Type;

/* renamed from: X.0gQ2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169070gQ2 {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;

    public static void LIZ(final Type type) {
        try {
            System.currentTimeMillis();
            GsonReflectExperiment.INSTANCE.forcePreloadAdapter(new Runnable() { // from class: X.0gpY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GsonHolder.LIZIZ().getGson().getAdapter(TypeToken.get(type));
                }
            });
        } catch (Error e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.h.GsonPreloadHelper", "cada", "java/lang/Error", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createAdapter error, class: ");
            sb.append(type);
            EnsureManager.ensureNotReachHere(e, StringBuilderCache.release(sb));
        }
    }
}
