package X;

import android.os.Process;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yeG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869810yeG {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;

    public final void LIZ() {
        Process.myTid();
        this.LIZIZ.invoke();
    }

    public final void LIZIZ() {
        Process.myTid();
        this.LIZ.invoke();
    }

    public C1869810yeG(Function0<Unit> startCallback, Function0<Unit> endCallback) {
        Intrinsics.checkNotNullParameter(startCallback, "startCallback");
        Intrinsics.checkNotNullParameter(endCallback, "endCallback");
        this.LIZ = startCallback;
        this.LIZIZ = endCallback;
    }
}
