package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Ruu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715290Ruu {
    public final int LIZ;
    public final long LIZIZ;
    public final InterfaceC730860Sev LIZJ;

    public C715290Ruu() {
        throw null;
    }

    public static C715290Ruu LIZ() {
        return new C715290Ruu(0);
    }

    public static C715290Ruu LIZJ() {
        return new C715290Ruu(1);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEPreviewControlOp{mType=");
        sb.append(this.LIZ);
        sb.append(", mSeekTo=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C715290Ruu(int i) {
        this(i, 0L);
    }

    public static C715290Ruu LIZIZ(long j) {
        return new C715290Ruu(2, j);
    }

    public static C715290Ruu LIZLLL(long j) {
        return new C715290Ruu(3, j);
    }

    public C715290Ruu(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = null;
    }
}
