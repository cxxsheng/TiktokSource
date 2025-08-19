package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SDQ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SDQ {
    public final String LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final String LIZLLL;
    public final float LJ;
    public final float LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SDQ)) {
            return false;
        }
        C0SDQ c0sdq = (C0SDQ) obj;
        return Intrinsics.areEqual(this.LIZ, c0sdq.LIZ) && Float.compare(this.LIZIZ, c0sdq.LIZIZ) == 0 && Float.compare(this.LIZJ, c0sdq.LIZJ) == 0 && Intrinsics.areEqual(this.LIZLLL, c0sdq.LIZLLL) && Float.compare(this.LJ, c0sdq.LJ) == 0 && Float.compare(this.LJFF, c0sdq.LJFF) == 0;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31;
        String str = this.LIZLLL;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Float.floatToIntBits(this.LJ)) * 31) + Float.floatToIntBits(this.LJFF);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageSyntheticResult(path=");
        sb.append(this.LIZ);
        sb.append(", uiWidth=");
        sb.append(this.LIZIZ);
        sb.append(", uiHeight=");
        sb.append(this.LIZJ);
        sb.append(", orgPath=");
        sb.append(this.LIZLLL);
        sb.append(", imageWidth=");
        sb.append(this.LJ);
        sb.append(", imageHeight=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0SDQ(float f, float f2, float f3, float f4, String path, String str) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = str;
        this.LJ = f3;
        this.LJFF = f4;
    }

    public /* synthetic */ C0SDQ(String str, float f, float f2, float f3, float f4, int i) {
        this((i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? 0.0f : f2, (i & 16) != 0 ? 0.0f : f3, (i & 32) != 0 ? 0.0f : f4, str, (String) null);
    }
}
