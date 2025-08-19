package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h8P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1196580h8P implements ByteXGenericLifecycleObserver {
    public final String a;
    public final int b;
    public final InterfaceC1196670h8Y c;
    public CountDownTimer d;
    public long e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            pause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            resume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            destroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void destroy() {
        CountDownTimer countDownTimer = this.d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.d = null;
        this.c.LIZIZ(this.e);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void resume() {
        CountDownTimer countDownTimer;
        CountDownTimer countDownTimer2;
        CountDownTimer countDownTimer3 = this.d;
        if (countDownTimer3 != null && !countDownTimer3.isCancelled() && (countDownTimer = this.d) != null && !countDownTimer.isFinished() && (countDownTimer2 = this.d) != null) {
            countDownTimer2.resume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final synchronized void pause() {
        CountDownTimer countDownTimer;
        CountDownTimer countDownTimer2;
        CountDownTimer countDownTimer3;
        CountDownTimer countDownTimer4 = this.d;
        if (countDownTimer4 != null && !countDownTimer4.isCancelled() && (countDownTimer = this.d) != null && !countDownTimer.isFinished() && (countDownTimer2 = this.d) != null && !countDownTimer2.isPaused() && (countDownTimer3 = this.d) != null) {
            countDownTimer3.pause();
        }
    }

    public C1196580h8P(String eventId, int i, C1014590cOs callBack) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.a = eventId;
        this.b = i;
        this.c = callBack;
        this.d = new CountDownTimer(i * 1000, 1000L, new C1141020fgn() { // from class: X.0h8X
            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onFinish() {
                this.a.c.onFinish();
            }

            @Override // X.C1141020fgn, com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onStart() {
                this.a.c.onStart();
            }

            @Override // X.C1141020fgn, com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onTick(long j) {
                C1196580h8P c1196580h8P = this.a;
                c1196580h8P.e = j;
                c1196580h8P.c.LIZ();
            }
        });
    }
}
