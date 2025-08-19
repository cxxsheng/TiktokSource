package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SQV, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SQV {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function1<Boolean, Unit> LIZJ;
    public final Function1<Integer, Unit> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C0SQV(Function0<Unit> onClickFullScreen, Function0<Unit> onClickPlay, Function1<? super Boolean, Unit> onUserTouchProgress, Function1<? super Integer, Unit> onProgressChanged) {
        Intrinsics.checkNotNullParameter(onClickFullScreen, "onClickFullScreen");
        Intrinsics.checkNotNullParameter(onClickPlay, "onClickPlay");
        Intrinsics.checkNotNullParameter(onUserTouchProgress, "onUserTouchProgress");
        Intrinsics.checkNotNullParameter(onProgressChanged, "onProgressChanged");
        this.LIZ = onClickFullScreen;
        this.LIZIZ = onClickPlay;
        this.LIZJ = onUserTouchProgress;
        this.LIZLLL = onProgressChanged;
    }
}
