package X;

import android.os.PersistableBundle;

/* renamed from: X.1C9d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2229861C9d {
    public static C2229851C9c LIZ(PersistableBundle persistableBundle) {
        C2229881C9f c2229881C9f = new C2229881C9f();
        c2229881C9f.LIZ = persistableBundle.getString("name");
        c2229881C9f.LIZJ = persistableBundle.getString("uri");
        c2229881C9f.LIZLLL = persistableBundle.getString("key");
        c2229881C9f.LJ = persistableBundle.getBoolean("isBot");
        c2229881C9f.LJFF = persistableBundle.getBoolean("isImportant");
        return new C2229851C9c(c2229881C9f);
    }

    public static PersistableBundle LIZIZ(C2229851C9c c2229851C9c) {
        String string;
        PersistableBundle persistableBundle = new PersistableBundle();
        CharSequence charSequence = c2229851C9c.LIZ;
        if (charSequence != null) {
            string = charSequence.toString();
        } else {
            string = null;
        }
        persistableBundle.putString("name", string);
        persistableBundle.putString("uri", c2229851C9c.LIZJ);
        persistableBundle.putString("key", c2229851C9c.LIZLLL);
        persistableBundle.putBoolean("isBot", c2229851C9c.LJ);
        persistableBundle.putBoolean("isImportant", c2229851C9c.LJFF);
        return persistableBundle;
    }
}
