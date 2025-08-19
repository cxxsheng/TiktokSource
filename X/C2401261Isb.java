package X;

import android.app.PendingIntent;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* renamed from: X.1Isb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2401261Isb {
    public final PendingIntent LIZ;
    public final IconCompat LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public PendingIntent LJFF;
    public final String LJI;

    public final C2401271Isc LIZ() {
        String str = this.LJI;
        if (str == null) {
            if (this.LIZ != null) {
                if (this.LIZIZ == null) {
                    throw new NullPointerException("Must supply an icon or shortcut for the bubble");
                }
            } else {
                throw new NullPointerException("Must supply pending intent or shortcut to bubble");
            }
        }
        PendingIntent pendingIntent = this.LIZ;
        PendingIntent pendingIntent2 = this.LJFF;
        IconCompat iconCompat = this.LIZIZ;
        int i = this.LIZJ;
        int i2 = this.LIZLLL;
        int i3 = this.LJ;
        C2401271Isc c2401271Isc = new C2401271Isc(pendingIntent, pendingIntent2, iconCompat, i, i2, i3, str);
        c2401271Isc.LJFF = i3;
        return c2401271Isc;
    }

    public C2401261Isb(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.LJI = str;
            return;
        }
        throw new NullPointerException("Bubble requires a non-null shortcut id");
    }

    public final void LIZIZ(int i, boolean z) {
        if (z) {
            this.LJ = i | this.LJ;
        } else {
            this.LJ = (~i) & this.LJ;
        }
    }

    public C2401261Isb(PendingIntent pendingIntent, IconCompat iconCompat) {
        if (pendingIntent != null) {
            if (iconCompat != null) {
                this.LIZ = pendingIntent;
                this.LIZIZ = iconCompat;
                return;
            }
            throw new NullPointerException("Bubbles require non-null icon");
        }
        throw new NullPointerException("Bubble requires non-null pending intent");
    }
}
