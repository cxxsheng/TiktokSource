package X;

import bytedance.jvm.time.DateTimeException;
import bytedance.jvm.time.ZoneId;
import bytedance.jvm.time.ZoneOffset;
import bytedance.jvm.time.temporal.ChronoField;
import java.text.ParsePosition;
import java.util.AbstractMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1HrI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2374971HrI implements InterfaceC2374831Hr4 {
    public static volatile Map.Entry<Integer, C2374981HrJ> c;
    public static volatile Map.Entry<Integer, C2374981HrJ> d;
    public final InterfaceC2374941HrF<ZoneId> a;
    public final String b;

    public final String toString() {
        return this.b;
    }

    public C2374981HrJ LIZ(C2374881Hr9 c2374881Hr9) {
        Map.Entry<Integer, C2374981HrJ> simpleImmutableEntry;
        C2374981HrJ c2374991HrK;
        Set<String> set = AbstractC21736419vL.LIZJ;
        int size = set.size();
        if (c2374881Hr9.LIZIZ) {
            simpleImmutableEntry = c;
        } else {
            simpleImmutableEntry = d;
        }
        if (simpleImmutableEntry == null || simpleImmutableEntry.getKey().intValue() != size) {
            synchronized (this) {
                if (c2374881Hr9.LIZIZ) {
                    simpleImmutableEntry = c;
                } else {
                    simpleImmutableEntry = d;
                }
                if (simpleImmutableEntry == null || simpleImmutableEntry.getKey().intValue() != size) {
                    Integer numValueOf = Integer.valueOf(size);
                    if (c2374881Hr9.LIZIZ) {
                        c2374991HrK = new C2374981HrJ("", null, null);
                    } else {
                        c2374991HrK = new C2374991HrK();
                    }
                    for (String str : set) {
                        c2374991HrK.LIZ(str, str);
                    }
                    simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry<>(numValueOf, c2374991HrK);
                    if (c2374881Hr9.LIZIZ) {
                        c = simpleImmutableEntry;
                    } else {
                        d = simpleImmutableEntry;
                    }
                }
            }
        }
        return simpleImmutableEntry.getValue();
    }

    public C2374971HrI(InterfaceC2374941HrF<ZoneId> interfaceC2374941HrF, String str) {
        this.a = interfaceC2374941HrF;
        this.b = str;
    }

    @Override // X.InterfaceC2374831Hr4
    public boolean format(C2375041HrP c2375041HrP, StringBuilder sb) {
        ZoneId zoneId = (ZoneId) c2375041HrP.LIZIZ(this.a);
        if (zoneId == null) {
            return false;
        }
        sb.append(zoneId.getId());
        return true;
    }

    @Override // X.InterfaceC2374831Hr4
    public final int parse(C2374881Hr9 c2374881Hr9, CharSequence charSequence, int i) {
        int i2;
        int length = charSequence.length();
        if (i <= length) {
            if (i == length) {
                return ~i;
            }
            char cCharAt = charSequence.charAt(i);
            if (cCharAt != '+' && cCharAt != '-') {
                int i3 = i + 2;
                if (length >= i3) {
                    char cCharAt2 = charSequence.charAt(i + 1);
                    if (c2374881Hr9.LIZ(cCharAt, 'U') && c2374881Hr9.LIZ(cCharAt2, 'T')) {
                        int i4 = i + 3;
                        if (length >= i4 && c2374881Hr9.LIZ(charSequence.charAt(i3), 'C')) {
                            return LIZIZ(c2374881Hr9, charSequence, i, i4, C2374841Hr5.f);
                        }
                        return LIZIZ(c2374881Hr9, charSequence, i, i3, C2374841Hr5.f);
                    }
                    if (c2374881Hr9.LIZ(cCharAt, 'G') && length >= (i2 = i + 3) && c2374881Hr9.LIZ(cCharAt2, 'M') && c2374881Hr9.LIZ(charSequence.charAt(i3), 'T')) {
                        int i5 = i + 4;
                        if (length >= i5 && c2374881Hr9.LIZ(charSequence.charAt(i2), '0')) {
                            c2374881Hr9.LJ(ZoneId.of("GMT0"));
                            return i5;
                        }
                        return LIZIZ(c2374881Hr9, charSequence, i, i2, C2374841Hr5.f);
                    }
                }
                C2374981HrJ c2374981HrJLIZ = LIZ(c2374881Hr9);
                ParsePosition parsePosition = new ParsePosition(i);
                String strLIZJ = c2374981HrJLIZ.LIZJ(charSequence, parsePosition);
                if (strLIZJ == null) {
                    if (c2374881Hr9.LIZ(cCharAt, 'Z')) {
                        c2374881Hr9.LJ(ZoneOffset.UTC);
                        return i + 1;
                    }
                    return ~i;
                }
                c2374881Hr9.LJ(ZoneId.of(strLIZJ));
                return parsePosition.getIndex();
            }
            return LIZIZ(c2374881Hr9, charSequence, i, i, C2374841Hr5.e);
        }
        throw new IndexOutOfBoundsException();
    }

    public static int LIZIZ(C2374881Hr9 c2374881Hr9, CharSequence charSequence, int i, int i2, C2374841Hr5 c2374841Hr5) {
        String upperCase = charSequence.subSequence(i, i2).toString().toUpperCase();
        if (i2 >= charSequence.length()) {
            c2374881Hr9.LJ(ZoneId.of(upperCase));
            return i2;
        }
        if (charSequence.charAt(i2) != '0' && !c2374881Hr9.LIZ(charSequence.charAt(i2), 'Z')) {
            C2374881Hr9 c2374881Hr92 = new C2374881Hr9(c2374881Hr9.LIZ);
            c2374881Hr92.LIZIZ = c2374881Hr9.LIZIZ;
            c2374881Hr92.LIZJ = c2374881Hr9.LIZJ;
            int i3 = c2374841Hr5.parse(c2374881Hr92, charSequence, i2);
            try {
                if (i3 < 0) {
                    if (c2374841Hr5 == C2374841Hr5.e) {
                        return ~i;
                    }
                    c2374881Hr9.LJ(ZoneId.of(upperCase));
                    return i2;
                }
                c2374881Hr9.LJ(ZoneId.ofOffset(upperCase, ZoneOffset.ofTotalSeconds((int) c2374881Hr92.LIZLLL(ChronoField.OFFSET_SECONDS).longValue())));
                return i3;
            } catch (DateTimeException unused) {
                return ~i;
            }
        }
        c2374881Hr9.LJ(ZoneId.of(upperCase));
        return i2;
    }
}
