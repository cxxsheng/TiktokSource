package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1EvO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301071EvO {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[mSampleRate = ");
        sb.append(this.LIZ);
        sb.append(", mFrameSampleNB = ");
        sb.append(this.LIZIZ);
        sb.append(", mBytePerSample = ");
        sb.append(this.LIZJ);
        sb.append(", mChannels = ");
        sb.append(this.LIZLLL);
        sb.append(", mFormat = ");
        sb.append(this.LJ);
        sb.append(", mIsPacked = ");
        sb.append(this.LJFF);
        sb.append(", mDuration = ");
        sb.append(this.LJI);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C2301071EvO(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
    }
}
