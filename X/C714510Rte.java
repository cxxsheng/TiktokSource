package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Rte, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714510Rte {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public boolean LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEMusicStartChangeOp{mStartMillis=");
        sb.append(this.LIZ);
        sb.append(", mDuration=");
        sb.append(this.LIZIZ);
        sb.append(", isSoundLoop=");
        sb.append(this.LIZJ);
        sb.append(", isFinishMusicAdjust=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C714510Rte(int i, int i2, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
    }
}
