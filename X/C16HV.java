package X;

import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16HV, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16HV {
    public final long LIZ;
    public final CountDownTimer LIZIZ;

    public C16HV(final Function0 onFinish) {
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        this.LIZ = PageSessionHandleDelay.DEFAULT;
        this.LIZIZ = new CountDownTimer(this.LIZ, this.LIZ, new CountDownTimer.CountDownTimerListener() { // from class: X.16HW
            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onStart() {
            }

            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onTick(long j) {
            }

            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onFinish() {
                onFinish.invoke();
            }
        });
    }
}
