package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bIX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972220bIX {
    public final String LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    /* JADX WARN: Illegal instructions before constructor call */
    public C972220bIX() {
        String str = null;
        long j = 0;
        this(str, str, str, j, j, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C972220bIX)) {
            return false;
        }
        C972220bIX c972220bIX = (C972220bIX) obj;
        return Intrinsics.areEqual(this.LIZ, c972220bIX.LIZ) && this.LIZIZ == c972220bIX.LIZIZ && this.LIZJ == c972220bIX.LIZJ && this.LIZLLL == c972220bIX.LIZLLL && Intrinsics.areEqual(this.LJ, c972220bIX.LJ) && Intrinsics.areEqual(this.LJFF, c972220bIX.LJFF) && Intrinsics.areEqual(this.LJI, c972220bIX.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.LJ;
        int iHashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PictureInfo(mImageTosKey=");
        sb.append(this.LIZ);
        sb.append(", mFileIndex=");
        sb.append(this.LIZIZ);
        sb.append(", mProgress=");
        sb.append(this.LIZJ);
        sb.append(", mErrorCode=");
        sb.append(this.LIZLLL);
        sb.append(", mErrorMsg=");
        sb.append(this.LJ);
        sb.append(", mMetaInfo=");
        sb.append(this.LJFF);
        sb.append(", mEncryptionMeta=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C972220bIX(String str, String str2, String str3, long j, long j2, int i) {
        int i2;
        String str4 = str3;
        String str5 = str2;
        long j3 = j;
        long j4 = j2;
        String str6 = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        this(i2, str6, (i & 16) != 0 ? null : str5, null, (i & 4) != 0 ? 0L : j3, (i & 8) != 0 ? 0L : j4, (i & 64) != 0 ? null : str4);
    }

    public C972220bIX(int i, String str, String str2, String str3, long j, long j2, String str4) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
    }
}
