package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0Fca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398170Fca {
    public static final char[] LIZ;
    public static final boolean[] LIZIZ;

    static {
        char[] charArray = "0123456789ABCDEF".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        LIZ = charArray;
        boolean[] zArr = new boolean[123];
        zArr[45] = true;
        zArr[46] = true;
        zArr[95] = true;
        char c = '0';
        do {
            zArr[c] = true;
            c = (char) (c + 1);
        } while (c < ':');
        char c2 = 'A';
        do {
            zArr[c2] = true;
            c2 = (char) (c2 + 1);
        } while (c2 < '[');
        char c3 = 'a';
        do {
            zArr[c3] = true;
            c3 = (char) (c3 + 1);
        } while (c3 < '{');
        LIZIZ = zArr;
    }

    public static String LIZ(String source) {
        String string;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source.length() != 0) {
            StringBuilder sb = null;
            int i = 0;
            while (i < source.length()) {
                char cCharAt = source.charAt(i);
                if ((Intrinsics.compare((int) cCharAt, 122) <= 0 && LIZIZ[cCharAt]) || StringsKt__StringsKt.contains$default((CharSequence) "", cCharAt, false, 2, (Object) null)) {
                    if (sb != null) {
                        sb.append(cCharAt);
                    }
                    i++;
                } else {
                    if (sb == null) {
                        sb = new StringBuilder(source.length());
                        sb.append((CharSequence) source, 0, i);
                    }
                    if (i >= 0 && i < source.length()) {
                        char cCharAt2 = source.charAt(i);
                        boolean zIsHighSurrogate = Character.isHighSurrogate(cCharAt2);
                        int iCharValue = cCharAt2;
                        if (zIsHighSurrogate) {
                            Character orNull = StringsKt___StringsKt.getOrNull(source, i + 1);
                            iCharValue = cCharAt2;
                            if (orNull != null) {
                                iCharValue = cCharAt2;
                                if (Character.isLowSurrogate(orNull.charValue())) {
                                    iCharValue = ((cCharAt2 << 10) + orNull.charValue()) - 56613888;
                                }
                            }
                        }
                        if (iCharValue < 128) {
                            sb.append("%");
                            char[] cArr = LIZ;
                            sb.append(cArr[(iCharValue >> 4) & 15]);
                            sb.append(cArr[iCharValue & 15]);
                        } else if ((iCharValue >>> 16) == 0) {
                            for (byte b : StringsKt__StringsJVMKt.encodeToByteArray(String.valueOf(cCharAt))) {
                                sb.append("%");
                                char[] cArr2 = LIZ;
                                sb.append(cArr2[(b >> 4) & 15]);
                                sb.append(cArr2[b & 15]);
                            }
                        } else if (65536 <= iCharValue && iCharValue < 1114112) {
                            for (byte b2 : StringsKt__StringsJVMKt.encodeToByteArray(StringsKt__StringsJVMKt.concatToString(new char[]{(char) ((iCharValue >>> 10) + 55232), (char) ((iCharValue & 1023) + 56320)}))) {
                                sb.append("%");
                                char[] cArr3 = LIZ;
                                sb.append(cArr3[(b2 >> 4) & 15]);
                                sb.append(cArr3[b2 & 15]);
                            }
                            i += 2;
                        }
                        i++;
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("index ");
                        sb2.append(i);
                        sb2.append(" was not in range ");
                        sb2.append(StringsKt__StringsKt.getIndices(source));
                        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb2));
                    }
                }
            }
            if (sb != null && (string = sb.toString()) != null) {
                return string;
            }
        }
        return source;
    }
}
