package X;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0iaV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1252440iaV {
    public final AbstractC1252460iaX LIZ;
    public volatile Object LIZIZ;

    public final Object LIZ() {
        Object obj;
        Object obj2 = this.LIZIZ;
        if (obj2 == null) {
            synchronized (this) {
                obj = this.LIZIZ;
                if (obj == null) {
                    obj = new Object();
                    this.LIZIZ = obj;
                }
            }
            return obj;
        }
        return obj2;
    }

    public final String toString() {
        double micros;
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[1];
        synchronized (LIZ()) {
            micros = TimeUnit.SECONDS.toMicros(1L) / ((AbstractC1252450iaW) this).LJ;
        }
        objArr[0] = Double.valueOf(micros);
        return String.format(locale, "RateLimiter[stableRate=%3.1fqps]", objArr);
    }

    public AbstractC1252440iaV(C1252400iaR c1252400iaR) {
        this.LIZ = c1252400iaR;
    }
}
