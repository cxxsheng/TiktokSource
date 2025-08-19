package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722880SHb {
    public final String LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final Float LIZLLL;
    public final Float LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C722880SHb)) {
            return false;
        }
        C722880SHb c722880SHb = (C722880SHb) obj;
        return Intrinsics.areEqual(this.LIZ, c722880SHb.LIZ) && Float.compare(this.LIZIZ, c722880SHb.LIZIZ) == 0 && Float.compare(this.LIZJ, c722880SHb.LIZJ) == 0 && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c722880SHb.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c722880SHb.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31;
        Float f = this.LIZLLL;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LJ;
        return iHashCode2 + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageStickerParam(imagePath=");
        sb.append(this.LIZ);
        sb.append(", imageWidth=");
        sb.append(this.LIZIZ);
        sb.append(", imageHeight=");
        sb.append(this.LIZJ);
        sb.append(", transformX=");
        sb.append(this.LIZLLL);
        sb.append(", transformY=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C722880SHb(String imagePath, float f, float f2, Float f3, Float f4) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        this.LIZ = imagePath;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
    }
}
