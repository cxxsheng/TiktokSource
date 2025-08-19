package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.msg.utils.task.TaskState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DKY, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DKY implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1DKW a;
    public final /* synthetic */ C1DKR b;
    public final /* synthetic */ C1DHS c;
    public final /* synthetic */ Object d;

    public C1DKY(C1DKW c1dkw, AbstractC2258091DJs abstractC2258091DJs, C1DHS c1dhs, Object obj) {
        this.a = c1dkw;
        this.b = abstractC2258091DJs;
        this.c = c1dhs;
        this.d = obj;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1DKV] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1DKX] */
    @Override // java.lang.Runnable
    public final void run() {
        C1DKR c1dkr = this.b;
        ?? r2 = new InterfaceC2258181DKb<Object, C1DKR<Object, Object>>() { // from class: X.1DKX
            @Override // X.InterfaceC2258181DKb
            public final void LIZIZ(AnonymousClass1813 task) {
                Intrinsics.checkNotNullParameter(task, "task");
            }

            @Override // X.InterfaceC2258181DKb
            public final void LIZJ(AnonymousClass1813 task) {
                Intrinsics.checkNotNullParameter(task, "task");
            }

            @Override // X.InterfaceC2258181DKb
            public final void LIZ(AnonymousClass1813 anonymousClass1813, AbstractC1607270roo<? extends Object, ? extends Throwable> result) {
                C1DKR task = (C1DKR) anonymousClass1813;
                Intrinsics.checkNotNullParameter(task, "task");
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.c.LIZJ(new C1DIW(task.LIZIZ, result));
                this.LIZ.a.LIZIZ.getAndSet(null);
                this.LIZ.a.LIZJ(null);
            }
        };
        c1dkr.getClass();
        TaskState<INPUT, OUTPUT, C1DKR<INPUT, OUTPUT>> taskState = c1dkr.LIZ;
        taskState.getClass();
        taskState.LIZ = c1dkr;
        C1DKZ c1dkz = new C1DKZ(r2);
        taskState.LIZIZ = c1dkz;
        c1dkz.LIZIZ(c1dkr);
        this.a.LIZJ(new RunnableC2258171DKa(this.b, new Runnable() { // from class: X.1DKV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1DKY c1dky = this.a;
                c1dky.b.LIZ.LIZLLL.LIZLLL(new C1DKU(c1dky.d));
            }
        }));
    }
}
