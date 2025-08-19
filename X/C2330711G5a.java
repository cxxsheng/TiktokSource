package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* renamed from: X.1G5a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2330711G5a implements C1G5U, Closeable {
    public static final Logger c = Logger.getLogger(C2330711G5a.class.getName());
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final C2330731G5c b;

    @Override // X.C1G5U
    public final C2330731G5c LIZ() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenTelemetrySdk{tracerProvider=");
        sb.append(this.b.a);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C1239110iF0 c1239110iF0LIZLLL;
        if (!this.a.compareAndSet(false, true)) {
            c.info("Multiple shutdown calls");
            c1239110iF0LIZLLL = C1239110iF0.LJ;
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.b.a.shutdown());
            c1239110iF0LIZLLL = C1239110iF0.LIZLLL(arrayList);
        }
        c1239110iF0LIZLLL.LIZJ(TimeUnit.SECONDS);
    }

    public C2330711G5a(C1G5Y c1g5y) {
        this.b = new C2330731G5c(c1g5y);
    }
}
