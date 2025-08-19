package X;

import com.facebook.common.logging.FLog;
import com.facebook.imagepipeline.producers.Consumer;

/* renamed from: X.0z6e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1887410z6e<T> implements Consumer<T> {
    public boolean LIZ;

    public static boolean isLast(int i) {
        return (i & 1) == 1;
    }

    public static int simpleStatusForIsLast(boolean z) {
        return z ? 1 : 0;
    }

    public static boolean statusHasAnyFlag(int i, int i2) {
        return (i & i2) != 0;
    }

    public static boolean statusHasFlag(int i, int i2) {
        return (i & i2) == i2;
    }

    public static int turnOffStatusFlag(int i, int i2) {
        return i & (~i2);
    }

    public abstract void LIZ(float f);

    public abstract void onCancellationImpl();

    public abstract void onFailureImpl(Throwable th);

    public abstract void onNewResultImpl(T t2, int i);

    @Override // com.facebook.imagepipeline.producers.Consumer
    public synchronized void onCancellation() {
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        try {
            onCancellationImpl();
        } catch (Exception e) {
            FLog.wtf(getClass(), "unhandled exception", e);
        }
    }

    public static boolean isNotLast(int i) {
        return !isLast(i);
    }

    @Override // com.facebook.imagepipeline.producers.Consumer
    public synchronized void onFailure(Throwable th) {
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        try {
            onFailureImpl(th);
        } catch (Exception e) {
            FLog.wtf(getClass(), "unhandled exception", e);
        }
    }

    @Override // com.facebook.imagepipeline.producers.Consumer
    public synchronized void onProgressUpdate(float f) {
        if (this.LIZ) {
            return;
        }
        try {
            LIZ(f);
        } catch (Exception e) {
            FLog.wtf(getClass(), "unhandled exception", e);
        }
    }

    @Override // com.facebook.imagepipeline.producers.Consumer
    public synchronized void onNewResult(T t2, int i) {
        if (this.LIZ) {
            return;
        }
        this.LIZ = isLast(i);
        try {
            onNewResultImpl(t2, i);
        } catch (Exception e) {
            FLog.wtf(getClass(), "unhandled exception", e);
        }
    }
}
