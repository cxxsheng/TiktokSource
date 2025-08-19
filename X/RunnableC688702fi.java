package X;

import android.view.ViewParent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.02fi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class RunnableC688702fi implements Runnable {
    public CallbackRunnable _d_p;
    public final Runnable a;
    public final ViewParent b;
    public int c;
    public int d;

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.d > 0 && this.c <= 0) {
            ViewParent viewParent = this.b;
            try {
                if (C688602fh.LIZJ.LIZ(viewParent, C688602fh.LJFF)) {
                    C688602fh.LIZJ.LJFF(viewParent, C688602fh.LJFF);
                    C688602fh.LJIIIZ.invoke(C688602fh.LJIIJ, Integer.valueOf(C688602fh.LIZJ.LIZJ(viewParent, C688602fh.LJIIIIZZ)));
                    return;
                }
                return;
            } catch (IllegalAccessException | InvocationTargetException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dra3.pau", "sktra27", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                return;
            }
        }
        int i = this.c;
        if (i > 0) {
            this.c = i - 1;
        }
        this.a.run();
    }

    public RunnableC688702fi(Runnable runnable, ViewParent viewParent) {
        this.a = runnable;
        this.b = viewParent;
    }
}
