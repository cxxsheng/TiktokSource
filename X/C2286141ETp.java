package X;

import android.os.SystemClock;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ETp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2286141ETp {
    public boolean LIZ;
    public final long LIZIZ = SystemClock.uptimeMillis();

    public final void LIZ(Consumer<Long> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        func.accept(Long.valueOf(SystemClock.uptimeMillis() - this.LIZIZ));
    }
}
