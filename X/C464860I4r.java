package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0I4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464860I4r implements C0I5C {
    public volatile long LIZ;
    public volatile long LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    @Override // X.C0I5C
    public final boolean isEnable() {
        return this.LIZJ;
    }

    public C464860I4r() {
        this.LIZ = 2000L;
        this.LIZIZ = 43200000L;
    }

    @Override // X.C0I5C
    public final long getDelayTime() {
        if (this.LIZ <= 0) {
            this.LIZ = 5000L;
        }
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UAIDWorkerConfig{delayTime=");
        sb.append(this.LIZ);
        sb.append(", pollingInterval=");
        sb.append(this.LIZIZ);
        sb.append(", enable=");
        sb.append(this.LIZJ);
        sb.append(", enableChinaMobile=");
        sb.append(this.LIZLLL);
        sb.append(", enableChinaUnicom=");
        sb.append(this.LJ);
        sb.append(", enableChinaTelecom=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C464860I4r(C464920I4x c464920I4x) {
        this.LIZ = c464920I4x.LIZ;
        this.LIZIZ = c464920I4x.LIZIZ;
        this.LIZJ = c464920I4x.LIZJ;
        this.LIZLLL = c464920I4x.LIZLLL;
        this.LJFF = c464920I4x.LJFF;
        this.LJ = c464920I4x.LJ;
    }
}
