package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0otV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractRunnableC1494860otV implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final int b;

    public AbstractRunnableC1494860otV(String taskName, String group, int i) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(group, "group");
        this.a = taskName;
        this.b = i;
    }
}
