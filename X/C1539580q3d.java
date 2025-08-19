package X;

import android.os.Handler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1539580q3d {
    public final Handler LIZ;
    public final Runnable LIZIZ;

    public C1539580q3d(TransmitHandler handler, Runnable runnable) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.LIZ = handler;
        this.LIZIZ = runnable;
    }
}
