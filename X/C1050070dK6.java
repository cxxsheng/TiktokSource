package X;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dK6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050070dK6 {
    public final String LIZ;
    public int LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;
    public String LJFF;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public C1050070dK6() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZ = string;
        this.LJFF = "";
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && Intrinsics.areEqual(C1050070dK6.class, obj.getClass())) {
            return Intrinsics.areEqual(((C1050070dK6) obj).LIZ, this.LIZ);
        }
        return false;
    }
}
