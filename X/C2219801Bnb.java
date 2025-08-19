package X;

import android.os.Build;
import java.util.Locale;

/* renamed from: X.1Bnb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219801Bnb {
    public static final C2219801Bnb LIZIZ;
    public final InterfaceC2219881Bnj LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        return this.LIZ.toString();
    }

    static {
        C2219801Bnb c2219801Bnb;
        Locale[] localeArr = new Locale[0];
        if (Build.VERSION.SDK_INT >= 24) {
            c2219801Bnb = new C2219801Bnb(new C2219861Bnh(C2219871Bni.LIZ(localeArr)));
        } else {
            c2219801Bnb = new C2219801Bnb(new C1294710jgg(localeArr));
        }
        LIZIZ = c2219801Bnb;
    }

    public C2219801Bnb(InterfaceC2219881Bnj interfaceC2219881Bnj) {
        this.LIZ = interfaceC2219881Bnj;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C2219801Bnb) && this.LIZ.equals(((C2219801Bnb) obj).LIZ)) {
            return true;
        }
        return false;
    }
}
