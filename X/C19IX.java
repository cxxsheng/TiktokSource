package X;

import android.os.CountDownTimer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19IX, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19IX {
    public final long LIZ;
    public final Function1<Long, Unit> LIZIZ;
    public CountDownTimer LIZJ;
    public long LIZLLL;

    public final void LIZ() {
        CountDownTimer countDownTimer = this.LIZJ;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.LIZJ = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19IX(long j, Function1<? super Long, Unit> onTick) {
        Intrinsics.checkNotNullParameter(onTick, "onTick");
        this.LIZ = j;
        this.LIZIZ = onTick;
        this.LIZLLL = j;
    }
}
