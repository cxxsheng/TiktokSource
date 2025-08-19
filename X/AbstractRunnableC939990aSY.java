package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aSY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractRunnableC939990aSY implements Runnable {
    public static final /* synthetic */ int c = 0;
    public CallbackRunnable _d_p;
    public final String a;
    public final String b;

    public AbstractRunnableC939990aSY(String taskName) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        this.a = taskName;
        this.b = "view_holder_task_group";
    }
}
