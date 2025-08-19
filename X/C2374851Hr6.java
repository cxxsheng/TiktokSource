package X;

import bytedance.jvm.time.format.SignStyle;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/* renamed from: X.1Hr6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374851Hr6 extends C2374861Hr7 {
    public final boolean g;

    @Override // X.C2374861Hr7
    public final C2374861Hr7 LIZIZ() {
        if (this.e == -1) {
            return this;
        }
        return new C2374851Hr6(this.a, this.b, this.c, this.g, -1);
    }

    @Override // X.C2374861Hr7
    public final String toString() {
        String str;
        if (this.g) {
            str = ",DecimalPoint";
        } else {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fraction(");
        sb.append(this.a);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.b);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.c);
        sb.append(str);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    @Override // X.C2374861Hr7
    public final boolean LIZ(C2374881Hr9 c2374881Hr9) {
        if (c2374881Hr9.LIZJ && this.b == this.c && !this.g) {
            return true;
        }
        return false;
    }

    @Override // X.C2374861Hr7
    public final C2374861Hr7 LIZJ(int i) {
        return new C2374851Hr6(this.a, this.b, this.c, this.g, this.e + i);
    }

    public C2374851Hr6(ChronoField chronoField) {
        this(chronoField, 0, 9, true, 0);
        Objects.requireNonNull(chronoField, "field");
        if (chronoField.range().isFixed()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Field must have a fixed set of values: ");
        sb.append(chronoField);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @Override // X.C2374861Hr7, X.InterfaceC2374831Hr4
    public final boolean format(C2375041HrP c2375041HrP, StringBuilder sb) {
        BigDecimal bigDecimalStripTrailingZeros;
        Long lLIZ = c2375041HrP.LIZ(this.a);
        if (lLIZ == null) {
            return false;
        }
        C2372511HnK c2372511HnK = c2375041HrP.LIZIZ.LIZJ;
        long jLongValue = lLIZ.longValue();
        ValueRange valueRangeRange = this.a.range();
        valueRangeRange.checkValidValue(jLongValue, this.a);
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(valueRangeRange.getMinimum());
        BigDecimal bigDecimalDivide = BigDecimal.valueOf(jLongValue).subtract(bigDecimalValueOf).divide(BigDecimal.valueOf(valueRangeRange.getMaximum()).subtract(bigDecimalValueOf).add(BigDecimal.ONE), 9, RoundingMode.FLOOR);
        if (bigDecimalDivide.compareTo(BigDecimal.ZERO) == 0) {
            bigDecimalStripTrailingZeros = BigDecimal.ZERO;
        } else {
            bigDecimalStripTrailingZeros = bigDecimalDivide.stripTrailingZeros();
        }
        if (bigDecimalStripTrailingZeros.scale() == 0) {
            if (this.b > 0) {
                if (this.g) {
                    sb.append(c2372511HnK.LIZLLL);
                }
                for (int i = 0; i < this.b; i++) {
                    sb.append(c2372511HnK.LIZ);
                }
                return true;
            }
            return true;
        }
        String strLIZ = c2372511HnK.LIZ(bigDecimalStripTrailingZeros.setScale(Math.min(Math.max(bigDecimalStripTrailingZeros.scale(), this.b), this.c), RoundingMode.FLOOR).toPlainString().substring(2));
        if (this.g) {
            sb.append(c2372511HnK.LIZLLL);
        }
        sb.append(strLIZ);
        return true;
    }

    @Override // X.C2374861Hr7, X.InterfaceC2374831Hr4
    public final int parse(C2374881Hr9 c2374881Hr9, CharSequence charSequence, int i) {
        int i2;
        int i3;
        int i4 = i;
        if (!c2374881Hr9.LIZJ && !LIZ(c2374881Hr9)) {
            i2 = 0;
        } else {
            i2 = this.b;
        }
        if (!c2374881Hr9.LIZJ && !LIZ(c2374881Hr9)) {
            i3 = 9;
        } else {
            i3 = this.c;
        }
        int length = charSequence.length();
        if (i4 == length) {
            if (i2 > 0) {
                return ~i4;
            }
            return i4;
        }
        if (this.g) {
            if (charSequence.charAt(i4) != c2374881Hr9.LIZ.LIZJ.LIZLLL) {
                if (i2 > 0) {
                    return ~i4;
                }
                return i4;
            }
            i4++;
        }
        int i5 = i2 + i4;
        if (i5 > length) {
            return ~i4;
        }
        int iMin = Math.min(i3 + i4, length);
        int i6 = 0;
        int i7 = i4;
        while (i7 < iMin) {
            int i8 = i7 + 1;
            int iCharAt = charSequence.charAt(i7) - c2374881Hr9.LIZ.LIZJ.LIZ;
            if (iCharAt >= 0 && iCharAt <= 9) {
                i6 = (i6 * 10) + iCharAt;
                i7 = i8;
            } else {
                if (i8 < i5) {
                    return ~i4;
                }
                i7 = i8 - 1;
                BigDecimal bigDecimalMovePointLeft = new BigDecimal(i6).movePointLeft(i7 - i4);
                ValueRange valueRangeRange = this.a.range();
                BigDecimal bigDecimalValueOf = BigDecimal.valueOf(valueRangeRange.getMinimum());
                return c2374881Hr9.LJFF(this.a, bigDecimalMovePointLeft.multiply(BigDecimal.valueOf(valueRangeRange.getMaximum()).subtract(bigDecimalValueOf).add(BigDecimal.ONE)).setScale(0, RoundingMode.FLOOR).add(bigDecimalValueOf).longValueExact(), i4, i7);
            }
        }
        BigDecimal bigDecimalMovePointLeft2 = new BigDecimal(i6).movePointLeft(i7 - i4);
        ValueRange valueRangeRange2 = this.a.range();
        BigDecimal bigDecimalValueOf2 = BigDecimal.valueOf(valueRangeRange2.getMinimum());
        return c2374881Hr9.LJFF(this.a, bigDecimalMovePointLeft2.multiply(BigDecimal.valueOf(valueRangeRange2.getMaximum()).subtract(bigDecimalValueOf2).add(BigDecimal.ONE)).setScale(0, RoundingMode.FLOOR).add(bigDecimalValueOf2).longValueExact(), i4, i7);
    }

    public C2374851Hr6(InterfaceC2375211Hrg interfaceC2375211Hrg, int i, int i2, boolean z, int i3) {
        super(interfaceC2375211Hrg, i, i2, SignStyle.NOT_NEGATIVE, i3);
        this.g = z;
    }
}
