package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0It1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractRunnableC484800It1 implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final int b;

    public AbstractRunnableC484800It1(String taskName, int i) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        this.a = taskName;
        this.b = i;
    }
}
