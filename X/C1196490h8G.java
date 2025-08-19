package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h8G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1196490h8G implements ByteXGenericLifecycleObserver {
    public final InterfaceC1196510h8I a;
    public CountDownTimer b;
    public long c;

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
        CountDownTimer countDownTimer = this.b;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.b = null;
        this.a.LIZIZ(this.c);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void resume() {
        CountDownTimer countDownTimer;
        CountDownTimer countDownTimer2;
        CountDownTimer countDownTimer3 = this.b;
        if (countDownTimer3 != null && !countDownTimer3.isCancelled() && (countDownTimer = this.b) != null && !countDownTimer.isFinished() && (countDownTimer2 = this.b) != null) {
            countDownTimer2.resume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final synchronized void pause() {
        CountDownTimer countDownTimer;
        CountDownTimer countDownTimer2;
        CountDownTimer countDownTimer3;
        CountDownTimer countDownTimer4 = this.b;
        if (countDownTimer4 != null && !countDownTimer4.isCancelled() && (countDownTimer = this.b) != null && !countDownTimer.isFinished() && (countDownTimer2 = this.b) != null && !countDownTimer2.isPaused() && (countDownTimer3 = this.b) != null) {
            countDownTimer3.pause();
        }
    }

    public C1196490h8G(String eventId, int i, C1196450h8C callBack) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.a = callBack;
        this.b = new CountDownTimer(i * 1000, 1000L, new C1141020fgn() { // from class: X.0h8H
            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onFinish() {
                this.a.a.onFinish();
            }

            @Override // X.C1141020fgn, com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onStart() {
                this.a.a.onStart();
            }

            @Override // X.C1141020fgn, com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onTick(long j) {
                C1196490h8G c1196490h8G = this.a;
                c1196490h8G.c = j;
                c1196490h8G.a.LIZ();
            }
        });
    }
}
