package X;

import bolts.Task;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoExpKt;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0223, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0223 {
    public static final void LIZ(final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Task.callInBackground(new Callable() { // from class: X.0222
            @Override // java.util.concurrent.Callable
            public final Object call() {
                PlayerJatoExpKt.LIZIZ(block);
                return Unit.INSTANCE;
            }
        });
    }
}
