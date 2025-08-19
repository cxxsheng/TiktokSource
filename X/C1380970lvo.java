package X;

import android.animation.AnimatorSet;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lvo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1380970lvo {
    public final View LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final Function0<Unit> LJ;
    public AnimatorSet LJFF;

    public C1380970lvo(View target, int i, Function0 onUnFoldFinish) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(onUnFoldFinish, "onUnFoldFinish");
        this.LIZ = target;
        this.LIZIZ = i;
        this.LIZJ = 200L;
        this.LIZLLL = 200L;
        this.LJ = onUnFoldFinish;
    }
}
