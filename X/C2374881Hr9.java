package X;

import bytedance.jvm.time.ZoneId;
import bytedance.jvm.time.temporal.ChronoField;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: X.1Hr9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374881Hr9 {
    public final C2374961HrH LIZ;
    public boolean LIZIZ = true;
    public boolean LIZJ = true;
    public final ArrayList<C2375061HrR> LIZLLL;

    public final C2375061HrR LIZJ() {
        return this.LIZLLL.get(r1.size() - 1);
    }

    public final String toString() {
        return LIZJ().toString();
    }

    public final Long LIZLLL(ChronoField chronoField) {
        return (Long) ((HashMap) LIZJ().a).get(chronoField);
    }

    public final void LJ(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        LIZJ().b = zoneId;
    }

    public C2374881Hr9(C2374961HrH c2374961HrH) {
        ArrayList<C2375061HrR> arrayList = new ArrayList<>();
        this.LIZLLL = arrayList;
        this.LIZ = c2374961HrH;
        arrayList.add(new C2375061HrR());
    }

    public final boolean LIZ(char c, char c2) {
        if (this.LIZIZ) {
            if (c == c2) {
                return true;
            }
            return false;
        }
        return LIZIZ(c, c2);
    }

    public static boolean LIZIZ(char c, char c2) {
        if (c != c2 && Character.toUpperCase(c) != Character.toUpperCase(c2) && Character.toLowerCase(c) != Character.toLowerCase(c2)) {
            return false;
        }
        return true;
    }

    public final int LJFF(InterfaceC2375211Hrg interfaceC2375211Hrg, long j, int i, int i2) {
        Objects.requireNonNull(interfaceC2375211Hrg, "field");
        Long l = (Long) ((HashMap) LIZJ().a).put(interfaceC2375211Hrg, Long.valueOf(j));
        if (l != null && l.longValue() != j) {
            return ~i;
        }
        return i2;
    }

    public final boolean LJI(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3) {
        if (i + i3 > charSequence.length() || i2 + i3 > charSequence2.length()) {
            return false;
        }
        if (this.LIZIZ) {
            for (int i4 = 0; i4 < i3; i4++) {
                if (charSequence.charAt(i + i4) != charSequence2.charAt(i2 + i4)) {
                    return false;
                }
            }
            return true;
        }
        for (int i5 = 0; i5 < i3; i5++) {
            char cCharAt = charSequence.charAt(i + i5);
            char cCharAt2 = charSequence2.charAt(i2 + i5);
            if (cCharAt != cCharAt2 && Character.toUpperCase(cCharAt) != Character.toUpperCase(cCharAt2) && Character.toLowerCase(cCharAt) != Character.toLowerCase(cCharAt2)) {
                return false;
            }
        }
        return true;
    }
}
