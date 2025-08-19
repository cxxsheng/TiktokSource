package X;

import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bvc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC996450bvc implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ C996460bvd b;
    public final /* synthetic */ Runnable c;

    public RunnableC996450bvc(int i, C996460bvd c996460bvd, Runnable runnable) {
        this.a = i;
        this.b = c996460bvd;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C996460bvd c996460bvd = this.b;
        Runnable task = this.c;
        int i = this.a - 1;
        c996460bvd.getClass();
        Intrinsics.checkNotNullParameter(task, "task");
        c996460bvd.LIZ = task;
        if (i <= 0) {
            task.run();
        } else {
            MainThreadPostUtils.LIZIZ(new RunnableC996450bvc(i, c996460bvd, task));
        }
    }
}
