package X;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04p9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1256804p9 {
    public final Function1<View, Unit> LIZ;
    public final Function1<View, Unit> LIZIZ;
    public final Function0<Boolean> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1256804p9(Function1<? super View, Unit> backViewClick, Function1<? super View, Unit> backViewReady, Function0<Boolean> isNote) {
        Intrinsics.checkNotNullParameter(backViewClick, "backViewClick");
        Intrinsics.checkNotNullParameter(backViewReady, "backViewReady");
        Intrinsics.checkNotNullParameter(isNote, "isNote");
        this.LIZ = backViewClick;
        this.LIZIZ = backViewReady;
        this.LIZJ = isNote;
    }
}
