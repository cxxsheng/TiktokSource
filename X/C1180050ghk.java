package X;

import bolts.Task;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.0ghk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180050ghk extends C1183440gnD {
    public static final /* synthetic */ int d = 0;
    public final List<Runnable> b;
    public boolean c;

    public C1180050ghk() {
        super(0);
        this.b = new ArrayList();
    }

    public final void Yk1() {
        for (final Runnable runnable : this.b) {
            Task.callInBackground(new Callable() { // from class: X.01cq
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    runnable.run();
                    return Unit.INSTANCE;
                }
            });
        }
        ((ArrayList) this.b).clear();
    }
}
