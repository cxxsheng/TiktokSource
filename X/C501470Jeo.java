package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jeo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501470Jeo {
    public static final void LIZ(final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0Jax
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                action.invoke();
            }
        });
    }
}
