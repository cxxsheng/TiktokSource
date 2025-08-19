package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.component.svg.parser.SVG;
import com.lynx.tasm.utils.UnitUtils;

/* renamed from: X.1HhL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2368801HhL implements Cloneable {
    public final float a;
    public final SVG.Unit b;

    public C2368801HhL() {
        this.a = 0.0f;
        this.b = SVG.Unit.px;
    }

    public final boolean LJIIIIZZ() {
        if (this.a < 0.0f) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIZ() {
        if (this.a == 0.0f) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(this.a));
        sb.append(this.b);
        return StringBuilderCache.release(sb);
    }

    public final float LIZJ(C2368781HhJ c2368781HhJ) {
        if (this.b == SVG.Unit.percent) {
            return (this.a * 1.0f) / 100.0f;
        }
        return LJFF(c2368781HhJ);
    }

    public final float LIZIZ(C2368781HhJ c2368781HhJ) {
        float f;
        if (this.b == SVG.Unit.percent) {
            C2368811HhM c2368811HhM = c2368781HhJ.LJ;
            C2338591GZi c2338591GZi = c2368811HhM.LJI;
            if (c2338591GZi == null && (c2338591GZi = c2368811HhM.LJFF) == null) {
                return this.a;
            }
            float fSqrt = c2338591GZi.LIZJ;
            if (fSqrt == c2338591GZi.LIZLLL) {
                f = this.a;
            } else {
                fSqrt = (float) (Math.sqrt((fSqrt * fSqrt) + (r1 * r1)) / 1.414213562373095d);
                f = this.a;
            }
            return (f * fSqrt) / 100.0f;
        }
        return LJFF(c2368781HhJ);
    }

    public final float LJII(C2368781HhJ c2368781HhJ) {
        if (this.b == SVG.Unit.percent) {
            C2368811HhM c2368811HhM = c2368781HhJ.LJ;
            C2338591GZi c2338591GZi = c2368811HhM.LJI;
            if (c2338591GZi == null && (c2338591GZi = c2368811HhM.LJFF) == null) {
                return this.a;
            }
            return (this.a * c2338591GZi.LIZLLL) / 100.0f;
        }
        return LJFF(c2368781HhJ);
    }

    public final float LJFF(C2368781HhJ c2368781HhJ) {
        float f;
        float f2;
        switch (C2368851HhQ.LIZ[this.b.ordinal()]) {
            case 1:
            case 2:
            case 3:
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a);
                sb.append(this.b.toString());
                String strRelease = StringBuilderCache.release(sb);
                float f3 = c2368781HhJ.LIZIZ;
                return UnitUtils.toPx(strRelease, f3, f3, 0.0f, 0.0f);
            case 4:
                return this.a * (c2368781HhJ.LIZIZ / 2.0f);
            case 5:
                float f4 = this.a;
                c2368781HhJ.getClass();
                return f4 * 96.0f;
            case 6:
                float f5 = this.a;
                c2368781HhJ.getClass();
                f = f5 * 96.0f;
                f2 = 2.54f;
                break;
            case 7:
                float f6 = this.a;
                c2368781HhJ.getClass();
                f = f6 * 96.0f;
                f2 = 25.4f;
                break;
            case 8:
                float f7 = this.a;
                c2368781HhJ.getClass();
                f = f7 * 96.0f;
                f2 = 72.0f;
                break;
            case 9:
                float f8 = this.a;
                c2368781HhJ.getClass();
                f = f8 * 96.0f;
                f2 = 6.0f;
                break;
            case 10:
                C2368811HhM c2368811HhM = c2368781HhJ.LJ;
                C2338591GZi c2338591GZi = c2368811HhM.LJI;
                if (c2338591GZi == null && (c2338591GZi = c2368811HhM.LJFF) == null) {
                    return this.a;
                }
                f = this.a * c2338591GZi.LIZJ;
                f2 = 100.0f;
                break;
                break;
            default:
                return this.a;
        }
        return f / f2;
    }

    public C2368801HhL(float f, SVG.Unit unit) {
        this.a = f;
        this.b = unit;
    }

    public final float LIZ(float f, float f2) {
        switch (C2368851HhQ.LIZ[this.b.ordinal()]) {
            case 1:
            case 2:
            case 3:
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a);
                sb.append(this.b.toString());
                return UnitUtils.toPx(StringBuilderCache.release(sb), f, f2, 0.0f, 0.0f);
            case 4:
            default:
                return this.a;
            case 5:
                return this.a * 96.0f;
            case 6:
                return (this.a * 96.0f) / 2.54f;
            case 7:
                return (this.a * 96.0f) / 25.4f;
            case 8:
                return (this.a * 96.0f) / 72.0f;
            case 9:
                return (this.a * 96.0f) / 6.0f;
        }
    }
}
