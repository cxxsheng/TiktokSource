package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SqK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737930SqK {
    public final float LIZ;
    public final float LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public float LJFF;
    public float LJI;

    public C737930SqK() {
        this(0.0f, 0.0f, null, false, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C737930SqK)) {
            return false;
        }
        C737930SqK c737930SqK = (C737930SqK) obj;
        return Float.compare(this.LIZ, c737930SqK.LIZ) == 0 && Float.compare(this.LIZIZ, c737930SqK.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, c737930SqK.LIZJ) && this.LIZLLL == c737930SqK.LIZLLL && Intrinsics.areEqual(this.LJ, c737930SqK.LJ);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31;
        String str = this.LIZJ;
        int iHashCode = (((iFloatToIntBits + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str2 = this.LJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerTransData(centerX=");
        sb.append(this.LIZ);
        sb.append(", centerY=");
        sb.append(this.LIZIZ);
        sb.append(", speakerID=");
        sb.append(this.LIZJ);
        sb.append(", hasReadTextAudio=");
        sb.append(this.LIZLLL);
        sb.append(", voiceEffectId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C737930SqK(float f, float f2, String str, boolean z, int i) {
        f = (i & 1) != 0 ? 0.0f : f;
        f2 = (i & 2) != 0 ? 0.0f : f2;
        str = (i & 4) != 0 ? null : str;
        z = (i & 8) != 0 ? false : z;
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = str;
        this.LIZLLL = z;
        this.LJ = null;
        this.LJFF = 1.0f;
    }
}
