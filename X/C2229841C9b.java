package X;

import android.app.Notification;
import android.app.Person;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1C9b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2229841C9b {
    public final CharSequence LIZ;
    public final long LIZIZ;
    public final C2229851C9c LIZJ;
    public final Bundle LIZLLL = new Bundle();
    public String LJ;
    public Uri LJFF;

    public final Notification.MessagingStyle.Message LIZJ() {
        Notification.MessagingStyle.Message messageLIZ;
        C2229851C9c c2229851C9c = this.LIZJ;
        CharSequence charSequence = null;
        Person personLIZIZ = null;
        if (Build.VERSION.SDK_INT >= 28) {
            CharSequence charSequence2 = this.LIZ;
            long j = this.LIZIZ;
            if (c2229851C9c != null) {
                personLIZIZ = C2229871C9e.LIZIZ(c2229851C9c);
            }
            messageLIZ = C2229921C9j.LIZIZ(charSequence2, j, personLIZIZ);
        } else {
            CharSequence charSequence3 = this.LIZ;
            long j2 = this.LIZIZ;
            if (c2229851C9c != null) {
                charSequence = c2229851C9c.LIZ;
            }
            messageLIZ = C2229941C9l.LIZ(charSequence3, j2, charSequence);
        }
        String str = this.LJ;
        if (str != null) {
            C2229941C9l.LIZIZ(messageLIZ, str, this.LJFF);
        }
        return messageLIZ;
    }

    public static Bundle[] LIZ(List<C2229841C9b> list) {
        Bundle[] bundleArr = new Bundle[list.size()];
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C2229841C9b c2229841C9b = list.get(i);
            c2229841C9b.getClass();
            Bundle bundle = new Bundle();
            CharSequence charSequence = c2229841C9b.LIZ;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", c2229841C9b.LIZIZ);
            C2229851C9c c2229851C9c = c2229841C9b.LIZJ;
            if (c2229851C9c != null) {
                bundle.putCharSequence("sender", c2229851C9c.LIZ);
                if (Build.VERSION.SDK_INT >= 28) {
                    C2229851C9c c2229851C9c2 = c2229841C9b.LIZJ;
                    c2229851C9c2.getClass();
                    Person personLIZIZ = C2229871C9e.LIZIZ(c2229851C9c2);
                    C2229921C9j.LIZ(personLIZIZ);
                    bundle.putParcelable("sender_person", personLIZIZ);
                } else {
                    bundle.putBundle("person", c2229841C9b.LIZJ.LIZIZ());
                }
            }
            String str = c2229841C9b.LJ;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = c2229841C9b.LJFF;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            Bundle bundle2 = c2229841C9b.LIZLLL;
            if (bundle2 != null) {
                bundle.putBundle("extras", bundle2);
            }
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public static List<C2229841C9b> LIZIZ(Parcelable[] parcelableArr) {
        C2229851C9c c2229851C9c;
        ArrayList arrayList = new ArrayList(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable instanceof Bundle) {
                Bundle bundle = (Bundle) parcelable;
                C2229841C9b c2229841C9b = null;
                try {
                    if (bundle.containsKey("text") && bundle.containsKey("time")) {
                        if (bundle.containsKey("person")) {
                            c2229851C9c = C2229851C9c.LIZ(bundle.getBundle("person"));
                        } else if (bundle.containsKey("sender_person") && Build.VERSION.SDK_INT >= 28) {
                            c2229851C9c = C2229871C9e.LIZ((Person) bundle.getParcelable("sender_person"));
                        } else if (bundle.containsKey("sender")) {
                            C2229881C9f c2229881C9f = new C2229881C9f();
                            c2229881C9f.LIZ = bundle.getCharSequence("sender");
                            c2229851C9c = new C2229851C9c(c2229881C9f);
                        } else {
                            c2229851C9c = null;
                        }
                        C2229841C9b c2229841C9b2 = new C2229841C9b(bundle.getCharSequence("text"), bundle.getLong("time"), c2229851C9c);
                        if (bundle.containsKey("type") && bundle.containsKey("uri")) {
                            String string = bundle.getString("type");
                            Uri uri = (Uri) bundle.getParcelable("uri");
                            c2229841C9b2.LJ = string;
                            c2229841C9b2.LJFF = uri;
                        }
                        if (bundle.containsKey("extras")) {
                            c2229841C9b2.LIZLLL.putAll(bundle.getBundle("extras"));
                        }
                        c2229841C9b = c2229841C9b2;
                    }
                } catch (ClassCastException unused) {
                }
                if (c2229841C9b != null) {
                    arrayList.add(c2229841C9b);
                }
            }
        }
        return arrayList;
    }

    public C2229841C9b(CharSequence charSequence, long j, C2229851C9c c2229851C9c) {
        this.LIZ = charSequence;
        this.LIZIZ = j;
        this.LIZJ = c2229851C9c;
    }
}
