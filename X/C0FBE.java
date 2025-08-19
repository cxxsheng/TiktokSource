package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FBE, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0FBE {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;

    public abstract float[] LIZ(float[] fArr);

    public abstract float LIZIZ(int i);

    public abstract float LIZJ(int i);

    public boolean LIZLLL() {
        return false;
    }

    public abstract float[] LJFF(float[] fArr);

    public int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        return ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" (id=");
        sb.append(this.LIZJ);
        sb.append(", model=");
        sb.append((Object) C0FBF.LIZIZ(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0FBE c0fbe = (C0FBE) obj;
        if (this.LIZJ != c0fbe.LIZJ || !Intrinsics.areEqual(this.LIZ, c0fbe.LIZ)) {
            return false;
        }
        return C0FBF.LIZ(this.LIZIZ, c0fbe.LIZIZ);
    }

    public float LJI(float f, float f2, float f3) {
        float[] fArr = {f, f2, f3};
        LJFF(fArr);
        return fArr[2];
    }

    public C0FBE(String str, long j, int i) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = i;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i >= -1 && i <= 63) {
        } else {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    public long LJ(float f, float f2, float f3) {
        LJFF(new float[]{f, f2, f3});
        return (Float.floatToRawIntBits(r3[0]) << 32) | (Float.floatToRawIntBits(r3[1]) & 4294967295L);
    }

    public long LJII(float f, float f2, float f3, float f4, C0FBE c0fbe) {
        float[] fArr = new float[(int) (this.LIZIZ >> 32)];
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        LIZ(fArr);
        return C0FB9.LIZ(fArr[0], fArr[1], fArr[2], f4, c0fbe);
    }
}
