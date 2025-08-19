package X;

import com.ss.android.ugc.aweme.util.CountDownTimer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0y2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846560y2l implements CountDownTimer.CountDownTimerListener {
    public Function1<? super Long, Unit> a;

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onFinish() {
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onStart() {
    }

    public C1846560y2l(Function1<? super Long, Unit> function1) {
        this.a = function1;
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        Function1<? super Long, Unit> function1 = this.a;
        if (function1 != null) {
            function1.invoke(Long.valueOf(j));
        }
    }
}
