package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Myu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractRunnableC590370Myu implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;

    static {
        new Object() { // from class: X.0Myw
        };
    }

    public AbstractRunnableC590370Myu(String taskName) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        this.a = "default_group";
    }
}
