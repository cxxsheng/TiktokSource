package X;

import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEStyClip;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yth, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879380yth {
    public final NLEResType LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public long LJFF;
    public long LJI;
    public NLEStyClip LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1879380yth)) {
            return false;
        }
        C1879380yth c1879380yth = (C1879380yth) obj;
        return this.LIZ == c1879380yth.LIZ && this.LIZIZ == c1879380yth.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1879380yth.LIZJ) && this.LIZLLL == c1879380yth.LIZLLL && this.LJ == c1879380yth.LJ && this.LJFF == c1879380yth.LJFF && this.LJI == c1879380yth.LJI && Intrinsics.areEqual(this.LJII, c1879380yth.LJII);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int iHashCode2 = (((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        long j2 = this.LJFF;
        int i = (iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJI;
        int i2 = (i + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        NLEStyClip nLEStyClip = this.LJII;
        return i2 + (nLEStyClip == null ? 0 : nLEStyClip.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialInfo(resourceType=");
        sb.append(this.LIZ);
        sb.append(", resourceDuration=");
        sb.append(this.LIZIZ);
        sb.append(", resourcePath=");
        sb.append(this.LIZJ);
        sb.append(", resourceWidth=");
        sb.append(this.LIZLLL);
        sb.append(", resourceHeight=");
        sb.append(this.LJ);
        sb.append(", resourceClipStart=");
        sb.append(this.LJFF);
        sb.append(", resourceClipEnd=");
        sb.append(this.LJI);
        sb.append(", clip=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1879380yth(NLEResType resourceType, long j, String resourcePath, int i, int i2, long j2, long j3, NLEStyClip nLEStyClip) {
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        this.LIZ = resourceType;
        this.LIZIZ = j;
        this.LIZJ = resourcePath;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = j2;
        this.LJI = j3;
        this.LJII = nLEStyClip;
    }
}
