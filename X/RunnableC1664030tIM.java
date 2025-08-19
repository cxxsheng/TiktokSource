package X;

import com.bytedance.android.horizon.preloader.HorizonPreloadManagerImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.0tIM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1664030tIM implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HorizonPreloadManagerImpl a;
    public final /* synthetic */ CopyOnWriteArraySet b;
    public final /* synthetic */ int c;
    public final /* synthetic */ CopyOnWriteArraySet d;
    public final /* synthetic */ AbstractC1663820tI1 e;

    public RunnableC1664030tIM(HorizonPreloadManagerImpl horizonPreloadManagerImpl, CopyOnWriteArraySet copyOnWriteArraySet, int i, CopyOnWriteArraySet copyOnWriteArraySet2, AbstractC1663820tI1 abstractC1663820tI1) {
        this.a = horizonPreloadManagerImpl;
        this.b = copyOnWriteArraySet;
        this.c = i;
        this.d = copyOnWriteArraySet2;
        this.e = abstractC1663820tI1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.LIZ(this.a.LJFF, new C1664020tIL(this));
    }
}
