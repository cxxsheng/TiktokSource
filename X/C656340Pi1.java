package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pi1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656340Pi1 {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final int LJ;
    public final Integer LJFF;
    public final int LJI;
    public final boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C656340Pi1)) {
            return false;
        }
        C656340Pi1 c656340Pi1 = (C656340Pi1) obj;
        return Float.compare(this.LIZ, c656340Pi1.LIZ) == 0 && Float.compare(this.LIZIZ, c656340Pi1.LIZIZ) == 0 && Float.compare(this.LIZJ, c656340Pi1.LIZJ) == 0 && Float.compare(this.LIZLLL, c656340Pi1.LIZLLL) == 0 && this.LJ == c656340Pi1.LJ && Intrinsics.areEqual(this.LJFF, c656340Pi1.LJFF) && this.LJI == c656340Pi1.LJI && this.LJII == c656340Pi1.LJII;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + this.LJ) * 31;
        Integer num = this.LJFF;
        return ((((iFloatToIntBits + (num == null ? 0 : num.hashCode())) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScoreInfo(curTone=");
        sb.append(this.LIZ);
        sb.append(", midiTone=");
        sb.append(this.LIZIZ);
        sb.append(", sentenceScore=");
        sb.append(this.LIZJ);
        sb.append(", avgScore=");
        sb.append(this.LIZLLL);
        sb.append(", curSentenceIndex=");
        sb.append(this.LJ);
        sb.append(", hitType=");
        sb.append(this.LJFF);
        sb.append(", comboCount=");
        sb.append(this.LJI);
        sb.append(", isSeekData=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C656340Pi1(float f, float f2, float f3, float f4, int i, Integer num, int i2, boolean z, int i3) {
        num = (i3 & 32) != 0 ? null : num;
        i2 = (i3 & 64) != 0 ? 0 : i2;
        z = (i3 & 128) != 0 ? false : z;
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = i;
        this.LJFF = num;
        this.LJI = i2;
        this.LJII = z;
    }
}
