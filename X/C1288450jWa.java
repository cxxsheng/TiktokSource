package X;

import android.text.TextUtils;
import android.util.Printer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0jWa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1288450jWa implements Printer {
    public final List<Printer> LIZ = new ArrayList();
    public final List<Printer> LIZIZ = new ArrayList();
    public final List<Printer> LIZJ = new ArrayList();
    public boolean LIZLLL = false;

    @Override // android.util.Printer
    public final void println(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.charAt(0) == '>' && this.LIZLLL) {
            Iterator it = ((ArrayList) this.LIZJ).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!((ArrayList) this.LIZ).contains(next)) {
                    ((ArrayList) this.LIZ).add(next);
                }
            }
            ((ArrayList) this.LIZJ).clear();
            this.LIZLLL = false;
        }
        ((ArrayList) this.LIZ).size();
        Iterator it2 = ((ArrayList) this.LIZ).iterator();
        while (it2.hasNext()) {
            Printer printer = (Printer) it2.next();
            if (printer != null && this != printer) {
                printer.println(str);
            }
        }
        str.charAt(0);
    }
}
