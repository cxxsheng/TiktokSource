package X;

import com.ss.android.ugc.aweme.util.CountDownTimer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Ii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20793716Ii {
    public final CountDownTimer LIZ;

    public final void LIZ() {
        if (this.LIZ.isPaused() && !this.LIZ.isFinished() && !this.LIZ.isCancelled()) {
            this.LIZ.resume();
        }
    }

    public C20793716Ii(final Function0 onTick) {
        Intrinsics.checkNotNullParameter(onTick, "onTick");
        this.LIZ = new CountDownTimer(Long.MAX_VALUE, 1000L, new CountDownTimer.CountDownTimerListener() { // from class: X.16Ij
            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onFinish() {
            }

            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onStart() {
            }

            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onTick(long j) {
                onTick.invoke();
            }
        });
    }
}
