package X;

import Y.ACallableS413S0100000_26;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gQ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169060gQ1 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Type type) {
        try {
            System.currentTimeMillis();
            GsonReflectExperiment.INSTANCE.forcePreloadAdapter(new Runnable() { // from class: X.0gpZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GsonHolder.LIZIZ().getGson().getAdapter(TypeToken.get(type));
                }
            });
        } catch (Error e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.pe.gso6", "cada", "java/lang/Error", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createAdapter error, class: ");
            sb.append(type);
            EnsureManager.ensureNotReachHere(e, StringBuilderCache.release(sb));
        }
    }

    public static void LIZIZ(String location, Type[] types) {
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(location, "location");
        if (Intrinsics.areEqual(AnonymousClass0107.LIZ, location)) {
            Task.callInBackground(new ACallableS413S0100000_26(types, 18));
        }
    }
}
