package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Observable;
import java.util.Observer;

/* renamed from: X.0Hft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451180Hft implements Observer {
    public final InterfaceC451210Hfw a;
    public int b = 1;
    public long c;

    public final void LIZ() {
        if (this.b != 1) {
            return;
        }
        this.b = 2;
        C451230Hfy.LIZ().addObserver(this);
        C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0Hfu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C451180Hft c451180Hft = this.a;
                if (c451180Hft.b == 2) {
                    c451180Hft.a.onDialogShowFailed("time out");
                    this.a.b = 1;
                }
            }
        }, 500L);
    }

    public C451180Hft(InterfaceC451210Hfw interfaceC451210Hfw) {
        this.a = interfaceC451210Hfw;
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            if (this.b == 2) {
                this.c = System.currentTimeMillis();
                C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0Hfv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C451180Hft c451180Hft = this.a;
                        if (c451180Hft.b == 3) {
                            c451180Hft.a.onDialogShow();
                        } else {
                            c451180Hft.a.onDialogShowFailed("dismiss after show too short");
                        }
                    }
                }, 500L);
                this.b = 3;
                return;
            }
            return;
        }
        if (this.b != 3) {
            return;
        }
        this.b = 1;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[fromBackgroundToForeground]backgroundToForegroundTimeCost:");
        sb.append(jCurrentTimeMillis);
        C0HZA.LIZIZ("SysDialogResultDetectHelper", StringBuilderCache.release(sb));
        if (jCurrentTimeMillis < 500) {
            return;
        }
        this.a.onDialogDismiss();
    }
}
