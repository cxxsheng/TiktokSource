package X;

import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0z46, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885830z46 {
    public static CharSequence LIZ(String str, CharSequence charSequence, Integer num) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        int length2 = charSequence.length();
        int i = 0;
        int i2 = 0;
        while (i < length && i2 < length2) {
            char cCharAt = str.charAt(i);
            char cCharAt2 = charSequence.charAt(i2);
            if (cCharAt != '#') {
                if (cCharAt != '\\') {
                    sb.append(cCharAt);
                } else {
                    i++;
                    if (i < length) {
                        char cCharAt3 = str.charAt(i);
                        if (cCharAt3 == '#') {
                            sb.append('#');
                        } else {
                            sb.append(cCharAt);
                            sb.append(cCharAt3);
                        }
                    } else {
                        sb.append(cCharAt);
                    }
                }
            } else {
                sb.append(cCharAt2);
                i2++;
            }
            i++;
        }
        int length3 = charSequence.length();
        if (num != null && num.intValue() == length3 && i < length) {
            while (i < length) {
                char cCharAt4 = str.charAt(i);
                if (cCharAt4 == '\\') {
                    i++;
                    if (i < length) {
                        char cCharAt5 = str.charAt(i);
                        if (cCharAt5 == '#') {
                            sb.append('#');
                        } else {
                            sb.append(cCharAt4);
                            sb.append(cCharAt5);
                        }
                    } else {
                        sb.append(cCharAt4);
                    }
                } else {
                    sb.append(cCharAt4);
                }
                i++;
            }
        }
        return sb.toString();
    }

    public static CharSequence LIZIZ(String str, int i, int i2, CharSequence charSequence) {
        Character orNull;
        Character orNull2;
        if (i > i2) {
            return charSequence;
        }
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        int i3 = i;
        for (int i4 = 0; i4 < i; i4++) {
            Character orNull3 = StringsKt___StringsKt.getOrNull(charSequence, i4);
            if (orNull3 != null && orNull3.charValue() == '#' && (orNull = StringsKt___StringsKt.getOrNull(str, i4)) != null && orNull.charValue() == '\\' && (orNull2 = StringsKt___StringsKt.getOrNull(str, i4 + 1)) != null && orNull2.charValue() == '#') {
                i3++;
            }
        }
        while (i3 < length && i < i2) {
            Character orNull4 = StringsKt___StringsKt.getOrNull(str, i3);
            Character orNull5 = StringsKt___StringsKt.getOrNull(charSequence, i);
            if (orNull4 != null) {
                if (orNull4.charValue() == '#') {
                    sb.append(orNull5);
                } else if (orNull4.charValue() == '\\' && (i3 = i3 + 1) < length && str.charAt(i3) != '#') {
                    i++;
                }
            }
            i++;
            i3++;
        }
        return sb.toString();
    }
}
