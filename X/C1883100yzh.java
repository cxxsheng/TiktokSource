package X;

import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.UnderlineSpan;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;

/* renamed from: X.0yzh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1883100yzh implements C1D2W {
    public static final IntRange[] d = {new IntRange(128, 687), new IntRange(CameraPositionConfigMaxFrameSize.DEFAULT, 1023), new IntRange(1536, 1791), new IntRange(3072, 3199), new IntRange(7616, 7679), new IntRange(7680, 7935), new IntRange(8192, 8351), new IntRange(8400, 8527), new IntRange(8592, 9215), new IntRange(9312, 9727), new IntRange(9728, 10223), new IntRange(10496, 10751), new IntRange(11008, 11263), new IntRange(11360, 11391), new IntRange(11776, 11903), new IntRange(42128, 42191), new IntRange(57344, 63743), new IntRange(65024, 65039), new IntRange(65072, 65103), new IntRange(126976, 127023), new IntRange(127136, 127231), new IntRange(127232, 128591), new IntRange(128640, 128767), new IntRange(129296, 129387), new IntRange(129408, 129504)};
    public final int a;
    public final Function1<Boolean, Unit> b;
    public int c;

    @Override // X.C1D2W
    public final void reset() {
        this.c = 0;
    }

    @Override // X.C1D2W
    public final int length() {
        return this.c;
    }

    public static boolean LIZIZ(int i) {
        for (IntRange intRange : d) {
            int first = intRange.getFirst();
            if (i <= intRange.getLast() && first <= i) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1883100yzh(int i, Function1<? super Boolean, Unit> thresholdWatcher) {
        Intrinsics.checkNotNullParameter(thresholdWatcher, "thresholdWatcher");
        this.a = i;
        this.b = thresholdWatcher;
    }

    public static int LIZ(int i, int i2, CharSequence charSequence) {
        int i3 = 0;
        while (i < i2) {
            char cCharAt = charSequence.charAt(i);
            if (LIZIZ(Character.codePointAt(charSequence, i))) {
                i3 += 2;
                i++;
            } else if (cCharAt != '\n') {
                if ((19968 <= cCharAt && cCharAt < 40870) || ((!Character.isLetter(cCharAt) || (!Character.isUpperCase(cCharAt) && !Character.isLowerCase(cCharAt))) && !(!Character.isLetterOrDigit(cCharAt)) && !Character.isDigit(cCharAt))) {
                    i3 += 2;
                } else {
                    i3++;
                }
            }
            i++;
        }
        return i3;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence source, int i, int i2, Spanned dest, int i3, int i4) {
        boolean z;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        if (Intrinsics.areEqual(source, "\n")) {
            return "";
        }
        int iLIZ = LIZ(0, dest.length(), dest) - LIZ(i3, i4, dest);
        this.c = iLIZ;
        int i5 = this.a - iLIZ;
        if (i5 <= 0) {
            this.b.invoke(Boolean.TRUE);
            return "";
        }
        int iLIZ2 = LIZ(i, i2, source);
        if (source instanceof Spanned) {
            Iterator it = ArrayIteratorKt.iterator(((Spanned) source).getSpans(0, source.length(), Object.class));
            while (it.hasNext()) {
                if (it.next() instanceof UnderlineSpan) {
                    z = true;
                    break;
                }
            }
            z = false;
            source = new Regex("\n").replace(source, "");
        } else {
            z = false;
            source = new Regex("\n").replace(source, "");
        }
        if (i5 >= iLIZ2) {
            this.c += iLIZ2;
            this.b.invoke(Boolean.FALSE);
        } else {
            this.c = this.a;
            int i6 = 0;
            int i7 = 0;
            while (i6 < source.length()) {
                char cCharAt = source.charAt(i6);
                if (LIZIZ(Character.codePointAt(source, i6)) || ((19968 <= cCharAt && cCharAt < 40870) || ((!Character.isLetter(cCharAt) || (!Character.isUpperCase(cCharAt) && !Character.isLowerCase(cCharAt))) && !(!Character.isLetterOrDigit(cCharAt)) && !Character.isDigit(cCharAt)))) {
                    i7 += 2;
                } else {
                    i7++;
                }
                int iMax = Math.max(source.toString().offsetByCodePoints(i6, 1), i6);
                if (i7 > i5) {
                    break;
                }
                i6 = iMax;
            }
            this.b.invoke(Boolean.TRUE);
            source = source.subSequence(i, i6);
            if (z) {
                SpannableString spannableString = new SpannableString(source);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new UnderlineSpan(), 0, source.length(), 33);
                return spannableString;
            }
        }
        return source;
    }
}
