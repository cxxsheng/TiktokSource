package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.19kU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class RunnableC21669119kU implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C21668819kR a;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        C21668519kO c21668519kO = this.a.LJIIIZ.LJJLIL;
        List<String> list = C21668819kR.LJIIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Task] closeCurrentSession currentSession is null : ");
        if (this.a.LJ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        c21668519kO.LJFF(0, list, StringBuilderCache.release(sb), new Object[0]);
        C21668819kR c21668819kR = this.a;
        if (c21668819kR.LJ != null) {
            if (c21668819kR.LJIIIIZZ) {
                c21668819kR.LJIIIZ.LJJLIL.LJFF(0, list, "[Task] is fired : so save session to Db", new Object[0]);
                C21668819kR c21668819kR2 = this.a;
                c21668819kR2.LJI.LIZJ(c21668819kR2.LJ);
            } else {
                c21668819kR.LJIIIZ.LJJLIL.LJFF(0, list, "[Task] is not fired : so save session in pendingSessions", new Object[0]);
                C21668819kR c21668819kR3 = this.a;
                ((ArrayList) c21668819kR3.LJII).add(c21668819kR3.LJ);
            }
            C21668819kR c21668819kR4 = this.a;
            c21668819kR4.LJ = null;
            c21668819kR4.LJI.LIZ();
            return;
        }
        c21668819kR.LJIIIZ.LJJLIL.LJIIJ(0, list, "[Task] closeCurrentSession found that currentSession is null", new Object[0]);
    }

    public RunnableC21669119kU(C21668819kR c21668819kR) {
        this.a = c21668819kR;
    }
}
