package X;

import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0HnK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455790HnK {
    public static RunnableC455770HnI LIZIZ;
    public static final C455790HnK LIZ = new C455790HnK();
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final RunnableC455810HnM LIZLLL = RunnableC455810HnM.a;
    public static final C455500Hmr LJ = new C455500Hmr(ApplicationHolder.getApplication());

    public static void LIZ() {
        if (LIZJ.getAndSet(true)) {
            return;
        }
        LIZLLL.run();
    }
}
