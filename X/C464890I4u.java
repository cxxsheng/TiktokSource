package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0I4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464890I4u implements C0I5C {
    public long LIZ;
    public long LIZIZ;
    public final boolean LIZJ;

    @Override // X.C0I5C
    public final boolean isEnable() {
        return this.LIZJ;
    }

    @Override // X.C0I5C
    public final long getDelayTime() {
        if (this.LIZ <= 0) {
            this.LIZ = 5000L;
        }
        return this.LIZ;
    }

    public C464890I4u() {
        this.LIZ = 5000L;
        this.LIZIZ = 86400000L;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PseudoCodeWorkerConfig{delayTime=");
        sb.append(this.LIZ);
        sb.append(", pollingInterval=");
        sb.append(this.LIZIZ);
        sb.append(", enable=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C464890I4u(C464940I4z c464940I4z) {
        this.LIZ = c464940I4z.LIZ;
        this.LIZIZ = c464940I4z.LIZIZ;
        this.LIZJ = c464940I4z.LIZJ;
    }
}
