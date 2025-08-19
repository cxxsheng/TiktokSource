package X;

import android.app.Application;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyAppTrimAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;

/* renamed from: X.1G3v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2330401G3v extends AbstractC1262030ipy {
    public final long LIZIZ;
    public final boolean LIZJ;
    public final float LIZLLL;
    public final int LJ;
    public long LJFF;

    public C2330401G3v() {
        Lazy lazy = StrategyAppTrimAB.LIZIZ;
        this.LIZIZ = ((C2330411G3w) lazy.getValue()).LIZJ() * 1000;
        this.LIZLLL = ((C2330411G3w) lazy.getValue()).LIZLLL();
        this.LIZJ = ((C2330411G3w) lazy.getValue()).LIZIZ();
        int iLJ = ((C2330411G3w) lazy.getValue()).LJ();
        if (iLJ < 5) {
            this.LJ = 5;
        } else if (iLJ > 80) {
            this.LJ = 80;
        } else {
            this.LJ = iLJ;
        }
    }

    @Override // X.AbstractC1262030ipy
    public final void LIZ(final C1263970it6 c1263970it6) {
        if (c1263970it6.LIZ == 2 || c1263970it6.LJII < this.LIZLLL) {
            return;
        }
        long j = c1263970it6.LIZJ;
        if (j - this.LJFF < this.LIZIZ) {
            return;
        }
        this.LJFF = j;
        c1263970it6.LIZ(64);
        final Application application = ApplicationHolder.getApplication();
        if (this.LIZJ) {
            C1268590j0Y c1268590j0YLIZ = C1268590j0Y.LIZ();
            c1268590j0YLIZ.LIZJ.post(new Runnable(application, c1263970it6) { // from class: X.1G3x
                public CallbackRunnable _d_p;
                public final /* synthetic */ Application a;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.onTrimMemory(this.b.LJ);
                }
            });
            return;
        }
        application.onTrimMemory(this.LJ);
    }
}
