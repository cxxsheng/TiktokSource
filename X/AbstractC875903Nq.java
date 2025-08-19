package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Nq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC875903Nq extends AbstractC886003Rn<Object> {
    public abstract String LJIIIZ();

    public final void LJIIJ(final Object value, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(value, "value");
        if (enterFrom.length() > 0 && !Intrinsics.areEqual(enterFrom, LJIIIZ())) {
            return;
        }
        SequenceWorkThread.LIZ(new Runnable() { // from class: X.03Nt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.LIZ(value);
            }
        });
    }
}
