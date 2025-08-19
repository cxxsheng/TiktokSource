package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DcT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347140DcT {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(int i) {
        String strValueOf;
        String strValueOf2;
        int i2 = i / 60;
        int i3 = i - (i2 * 60);
        StringBuilder sb = StringBuilderCache.get();
        if (i2 < 10) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('0');
            sb2.append(i2);
            strValueOf = StringBuilderCache.release(sb2);
        } else {
            strValueOf = String.valueOf(i2);
        }
        sb.append(strValueOf);
        sb.append(':');
        if (i3 < 10) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('0');
            sb3.append(i3);
            strValueOf2 = StringBuilderCache.release(sb3);
        } else {
            strValueOf2 = String.valueOf(i3);
        }
        sb.append(strValueOf2);
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(long j) {
        String strValueOf;
        String strValueOf2;
        long j2 = 60;
        long j3 = j / j2;
        long j4 = j - (j2 * j3);
        StringBuilder sb = StringBuilderCache.get();
        if (j3 < 10) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('0');
            sb2.append(j3);
            strValueOf = StringBuilderCache.release(sb2);
        } else {
            strValueOf = String.valueOf(j3);
        }
        sb.append(strValueOf);
        sb.append(':');
        if (j4 < 10) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('0');
            sb3.append(j4);
            strValueOf2 = StringBuilderCache.release(sb3);
        } else {
            strValueOf2 = String.valueOf(j4);
        }
        sb.append(strValueOf2);
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(int i) {
        if (i % 100 == 0) {
            return String.valueOf(i / 100);
        }
        if (i % 10 == 0) {
            String str = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(LIZ(i, 1))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        String str2 = String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(LIZ(i, 2))}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public static String LJ(long j) {
        long j2 = 100;
        if (j % j2 == 0) {
            return String.valueOf(j / j2);
        }
        if (j % 10 == 0) {
            String str = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(LIZ(j, 1))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        String str2 = String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(LIZ(j, 2))}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public static double LIZ(double d, int i) {
        if (i >= 0) {
            return new BigDecimal(String.valueOf(d)).divide(new BigDecimal(String.valueOf(100.0d)), i, 4).doubleValue();
        }
        throw new IllegalArgumentException("The scale must be a positive integer or zero");
    }
}
