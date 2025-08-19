package X;

import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12l8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19889512l8 {
    public static final C19889512l8 LIZ = new C19889512l8();
    public static final String LIZIZ = "feed_";
    public static int LIZJ;
    public static int LIZLLL;

    static {
        new HashSet();
        LIZLLL = 8;
    }

    public static void LIZ(final String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable(scene) { // from class: X.12lD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19889512l8.LIZ.getClass();
            }
        });
    }
}
