package X;

import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uI5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1702300uI5 {
    public static final void LIZ(final Runnable runnable, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ImTask.callInBackground(name, new Callable() { // from class: X.01cn
            @Override // java.util.concurrent.Callable
            public final Object call() {
                runnable.run();
                return Unit.INSTANCE;
            }
        });
    }
}
