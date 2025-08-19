package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aa8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269250Aa8 {
    public final boolean LIZ;
    public final IImageModel LIZIZ;
    public final IImageModel LIZJ;
    public final long LIZLLL;
    public final float LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C269250Aa8)) {
            return false;
        }
        C269250Aa8 c269250Aa8 = (C269250Aa8) obj;
        return this.LIZ == c269250Aa8.LIZ && Intrinsics.areEqual(this.LIZIZ, c269250Aa8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c269250Aa8.LIZJ) && this.LIZLLL == c269250Aa8.LIZLLL && Float.compare(this.LJ, c269250Aa8.LJ) == 0;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        IImageModel iImageModel = this.LIZIZ;
        int iHashCode = (i + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31;
        IImageModel iImageModel2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (iImageModel2 != null ? iImageModel2.hashCode() : 0)) * 31;
        long j = this.LIZLLL;
        return ((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + Float.floatToIntBits(this.LJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidProfileCardData(mIsAnchor=");
        sb.append(this.LIZ);
        sb.append(", mLabel=");
        sb.append(this.LIZIZ);
        sb.append(", mAvatar=");
        sb.append(this.LIZJ);
        sb.append(", mNumOfLink=");
        sb.append(this.LIZLLL);
        sb.append(", mScore=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C269250Aa8(boolean z, IImageModel iImageModel, IImageModel iImageModel2, long j, float f) {
        this.LIZ = z;
        this.LIZIZ = iImageModel;
        this.LIZJ = iImageModel2;
        this.LIZLLL = j;
        this.LJ = f;
    }
}
