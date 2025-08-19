package X;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R0n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C693100R0n {
    public final Function1<View, Unit> LIZ;
    public final Function1<Boolean, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C693100R0n(Function1<? super View, Unit> updateViewRect, Function1<? super Boolean, Unit> updateTouchingArea) {
        Intrinsics.checkNotNullParameter(updateViewRect, "updateViewRect");
        Intrinsics.checkNotNullParameter(updateTouchingArea, "updateTouchingArea");
        this.LIZ = updateViewRect;
        this.LIZIZ = updateTouchingArea;
    }
}
