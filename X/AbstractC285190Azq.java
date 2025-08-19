package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Azq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC285190Azq implements InterfaceRunnableC2272951Dr8 {
    public CallbackRunnable _d_p;
    public volatile int a;
    public volatile boolean b;
    public volatile boolean c;

    @Override // X.InterfaceRunnableC2272951Dr8
    public int getPriority() {
        return 0;
    }

    @Override // X.InterfaceRunnableC2272951Dr8
    public int getTaskType() {
        return 1;
    }

    @Override // X.InterfaceRunnableC2272951Dr8
    public abstract void onRelease();

    @Override // java.lang.Runnable
    public abstract void run();

    @Override // X.InterfaceRunnableC2272951Dr8
    public final void Gg() {
        if (this.a == 1) {
            this.c = true;
        } else {
            this.a = 4;
            onRelease();
        }
    }

    public final boolean LIZ() {
        if (!this.b && !this.c) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceRunnableC2272951Dr8
    public final void cancelTask() {
        if (this.a == 0) {
            this.a = 3;
        } else {
            if (this.a != 1) {
                return;
            }
            this.b = true;
        }
    }

    @Override // X.InterfaceRunnableC2272951Dr8
    public final void IS() {
        if (this.a == 0) {
            this.a = 1;
            run();
            this.a = 2;
            if (this.b) {
                this.b = false;
                this.a = 3;
            }
            if (this.c) {
                this.c = false;
                this.a = 4;
                onRelease();
            }
        }
    }
}
