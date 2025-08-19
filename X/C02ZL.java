package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.02ZL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ZL {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final int LJFF;
    public final float LJI;
    public final float LJII;
    public final int LJIIIIZZ;
    public final float LJIIIZ;
    public Map<String, String> LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02ZL)) {
            return false;
        }
        C02ZL c02zl = (C02ZL) obj;
        return Float.compare(this.LIZ, c02zl.LIZ) == 0 && Float.compare(this.LIZIZ, c02zl.LIZIZ) == 0 && Float.compare(this.LIZJ, c02zl.LIZJ) == 0 && Float.compare(this.LIZLLL, c02zl.LIZLLL) == 0 && Float.compare(this.LJ, c02zl.LJ) == 0 && this.LJFF == c02zl.LJFF && Float.compare(this.LJI, c02zl.LJI) == 0 && Float.compare(this.LJII, c02zl.LJII) == 0 && this.LJIIIIZZ == c02zl.LJIIIIZZ && Float.compare(this.LJIIIZ, c02zl.LJIIIZ) == 0;
    }

    public final int hashCode() {
        return (((((((((((((((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31) + this.LJFF) * 31) + Float.floatToIntBits(this.LJI)) * 31) + Float.floatToIntBits(this.LJII)) * 31) + this.LJIIIIZZ) * 31) + Float.floatToIntBits(this.LJIIIZ);
    }

    public C02ZL() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0.0f);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            ProfParams(\n                loadMs=");
        sb.append(this.LIZ);
        sb.append(",\n                prefillMs=");
        sb.append(this.LIZIZ);
        sb.append(",\n                prefillTokens=");
        sb.append(this.LIZJ);
        sb.append(",\n                prefillSampleMs=");
        sb.append(this.LIZLLL);
        sb.append(",\n                decodingMs=");
        sb.append(this.LJ);
        sb.append(",\n                decodingTokens=");
        sb.append(this.LJFF);
        sb.append(",\n                decodingSampleMs=");
        sb.append(this.LJI);
        sb.append(",\n                sampleMs=");
        sb.append(this.LJII);
        sb.append(",\n                sampleTokens=");
        sb.append(this.LJIIIIZZ);
        sb.append(",\n                totalMs=");
        sb.append(this.LJIIIZ);
        sb.append("\n            )\n        ");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }

    public C02ZL(float f, float f2, float f3, float f4, float f5, int i, float f6, float f7, int i2, float f8) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
        this.LJFF = i;
        this.LJI = f6;
        this.LJII = f7;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = f8;
    }
}
