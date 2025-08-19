package X;

import android.app.Person;
import android.graphics.drawable.Icon;
import androidx.core.graphics.drawable.IconCompat;

/* renamed from: X.1C9e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2229871C9e {
    public static C2229851C9c LIZ(Person person) {
        IconCompat iconCompatCreateFromIcon;
        C2229881C9f c2229881C9f = new C2229881C9f();
        c2229881C9f.LIZ = person.getName();
        if (person.getIcon() != null) {
            iconCompatCreateFromIcon = IconCompat.createFromIcon(person.getIcon());
        } else {
            iconCompatCreateFromIcon = null;
        }
        c2229881C9f.LIZIZ = iconCompatCreateFromIcon;
        c2229881C9f.LIZJ = person.getUri();
        c2229881C9f.LIZLLL = person.getKey();
        c2229881C9f.LJ = person.isBot();
        c2229881C9f.LJFF = person.isImportant();
        return new C2229851C9c(c2229881C9f);
    }

    public static Person LIZIZ(C2229851C9c c2229851C9c) {
        Icon icon;
        Person.Builder name = new Person.Builder().setName(c2229851C9c.LIZ);
        IconCompat iconCompat = c2229851C9c.LIZIZ;
        if (iconCompat != null) {
            icon = iconCompat.toIcon();
        } else {
            icon = null;
        }
        return name.setIcon(icon).setUri(c2229851C9c.LIZJ).setKey(c2229851C9c.LIZLLL).setBot(c2229851C9c.LJ).setImportant(c2229851C9c.LJFF).build();
    }
}
