package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttapkdiffpatch.applier.DiffType;

/* renamed from: X.19wV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21743619wV {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final DiffType LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final long LJI;
    public final C21743219wR LJII;
    public final long LJIIIIZZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTPatch{mMagicString='");
        sb.append("APKD");
        sb.append('\'');
        sb.append(", mMajorVersion=");
        sb.append(this.LIZ);
        sb.append(", mMinorVersion=");
        sb.append(this.LIZIZ);
        sb.append(", mExtendedInfoLength=");
        sb.append(this.LIZJ);
        sb.append(", mDiffType=");
        sb.append(this.LIZLLL);
        sb.append(", mOldApkMd5='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", mNewApkMd5='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append(", mDiffFileLength=");
        sb.append(this.LJI);
        sb.append(", mDiffFileOffset=");
        sb.append(0);
        sb.append(", mDiffFileCrc32='");
        sb.append(this.LJIIIIZZ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C21743619wV(int i, int i2, int i3, DiffType diffType, String str, String str2, long j, C21743219wR c21743219wR, long j2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = diffType;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = j;
        this.LJII = c21743219wR;
        this.LJIIIIZZ = j2;
    }
}
