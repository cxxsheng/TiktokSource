package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282920jNf {
    public boolean LIZ;
    public boolean LIZIZ;
    public long LIZJ = 120;
    public long LIZLLL = 600;
    public long LJ = 1200;
    public long LJFF = 120;
    public long LJI = 600;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CpuConfig{mEnableUpload=");
        sb.append(this.LIZ);
        sb.append(", mCollectAllProcess=");
        sb.append(this.LIZIZ);
        sb.append(", mFrontCollectInterval=");
        sb.append(this.LIZJ);
        sb.append(", mBackCollectInterval=");
        sb.append(this.LIZLLL);
        sb.append(", mMonitorInterval=");
        sb.append(this.LJ);
        sb.append(", mFrontThreadCollectInterval=");
        sb.append(this.LJFF);
        sb.append(", mBackThreadCollectInterval=");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
