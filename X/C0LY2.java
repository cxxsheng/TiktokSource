package X;

import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;

/* renamed from: X.0LY2, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class C0LY2<P, R> {
    public final CoroutineDispatcher LIZ;

    public C0LY2() {
        ImThreadManager imThreadManager = ImThreadManager.LIZ;
        ExecutorCoroutineDispatcher dispatcher = ImThreadManager.LIZIZ();
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.LIZ = dispatcher;
    }
}
