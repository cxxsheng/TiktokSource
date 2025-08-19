package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.13Zt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20074613Zt implements InterfaceC20097813dd {
    public final String LIZ;
    public final Runnable LIZIZ;

    @Override // X.InterfaceC20097813dd
    public boolean LIZ() {
        return !(this instanceof C20086913bs);
    }

    public final String LIZJ() {
        String str = this.LIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC20097813dd
    public final void LIZIZ() {
        SystemClock.elapsedRealtimeNanos();
        this.LIZIZ.run();
        SystemClock.elapsedRealtimeNanos();
        LIZ();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ());
        sb.append(" -> ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    public AbstractC20074613Zt(String str, Runnable runnable) {
        this.LIZ = str;
        this.LIZIZ = runnable;
    }
}
