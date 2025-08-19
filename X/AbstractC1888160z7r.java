package X;

import android.os.SystemClock;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0z7r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1888160z7r<T> extends AbstractC1888120z7n<T> {
    public CallbackRunnable _d_p;
    public long f;
    public long g;

    public void enqueue() {
        this.f = SystemClock.elapsedRealtime();
    }

    public long getPendingTime() {
        long j = this.g;
        if (j <= 0) {
            return 0L;
        }
        return j;
    }

    public void dequeue() {
        if (this.f > 0) {
            this.g = SystemClock.elapsedRealtime() - this.f;
        }
    }

    public AbstractC1888160z7r(Consumer<T> consumer, ProducerListener producerListener, String str, String str2) {
        super(consumer, producerListener, str, str2);
    }
}
