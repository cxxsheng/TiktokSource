package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UpU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC788370UpU implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final List<Function0<Unit>> b;

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(" preload start");
        IMLog.i(StringBuilderCache.release(sb));
        Iterator<Function0<Unit>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        ((ArrayList) this.b).clear();
    }

    public final void LIZ(final Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ((ArrayList) this.b).add(new Function0<Unit>(task) { // from class: X.0UpV
            public final Function0<Unit> a;
            public volatile boolean b;

            @Override // kotlin.jvm.functions.Function0
            public final Unit invoke() {
                if (!this.b) {
                    synchronized (this) {
                        if (!this.b) {
                            this.a.invoke();
                            this.b = true;
                        }
                    }
                }
                return Unit.INSTANCE;
            }

            {
                Intrinsics.checkNotNullParameter(task, "delegate");
                this.a = task;
            }
        });
    }

    public RunnableC788370UpU(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.a = tag;
        this.b = new ArrayList();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(" start touch collect");
        IMLog.i(StringBuilderCache.release(sb));
    }
}
