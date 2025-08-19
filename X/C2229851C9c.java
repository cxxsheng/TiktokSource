package X;

import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* renamed from: X.1C9c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2229851C9c {
    public final CharSequence LIZ;
    public final IconCompat LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public final Bundle LIZIZ() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("name", this.LIZ);
        IconCompat iconCompat = this.LIZIZ;
        if (iconCompat != null) {
            bundle = iconCompat.toBundle();
        } else {
            bundle = null;
        }
        bundle2.putBundle("icon", bundle);
        bundle2.putString("uri", this.LIZJ);
        bundle2.putString("key", this.LIZLLL);
        bundle2.putBoolean("isBot", this.LJ);
        bundle2.putBoolean("isImportant", this.LJFF);
        return bundle2;
    }

    public C2229851C9c(C2229881C9f c2229881C9f) {
        this.LIZ = c2229881C9f.LIZ;
        this.LIZIZ = c2229881C9f.LIZIZ;
        this.LIZJ = c2229881C9f.LIZJ;
        this.LIZLLL = c2229881C9f.LIZLLL;
        this.LJ = c2229881C9f.LJ;
        this.LJFF = c2229881C9f.LJFF;
    }

    public static C2229851C9c LIZ(Bundle bundle) {
        IconCompat iconCompatCreateFromBundle;
        Bundle bundle2 = bundle.getBundle("icon");
        C2229881C9f c2229881C9f = new C2229881C9f();
        c2229881C9f.LIZ = bundle.getCharSequence("name");
        if (bundle2 != null) {
            iconCompatCreateFromBundle = IconCompat.createFromBundle(bundle2);
        } else {
            iconCompatCreateFromBundle = null;
        }
        c2229881C9f.LIZIZ = iconCompatCreateFromBundle;
        c2229881C9f.LIZJ = bundle.getString("uri");
        c2229881C9f.LIZLLL = bundle.getString("key");
        c2229881C9f.LJ = bundle.getBoolean("isBot");
        c2229881C9f.LJFF = bundle.getBoolean("isImportant");
        return new C2229851C9c(c2229881C9f);
    }
}
