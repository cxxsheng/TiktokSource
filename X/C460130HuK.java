package X;

import android.app.Notification;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: X.0HuK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C460130HuK extends NotificationCompat.Style {
    public final ArrayList<CharSequence> LJ = new ArrayList<>();

    @Override // androidx.core.app.NotificationCompat.Style
    public final String LJII() {
        return "androidx.core.app.NotificationCompat$InboxStyle";
    }

    @Override // androidx.core.app.NotificationCompat.Style
    public final void LIZLLL(Bundle bundle) {
        super.LIZLLL(bundle);
        bundle.remove("android.textLines");
    }

    @Override // androidx.core.app.NotificationCompat.Style
    public final void LJIIJJI(Bundle bundle) {
        super.LJIIJJI(bundle);
        this.LJ.clear();
        if (bundle.containsKey("android.textLines")) {
            Collections.addAll(this.LJ, bundle.getCharSequenceArray("android.textLines"));
        }
    }

    @Override // androidx.core.app.NotificationCompat.Style
    public final void LIZIZ(InterfaceC460120HuJ interfaceC460120HuJ) {
        Notification.InboxStyle inboxStyleLIZJ = C460140HuL.LIZJ(C460140HuL.LIZIZ(((C1C9R) interfaceC460120HuJ).LIZIZ), this.LIZIZ);
        if (this.LIZLLL) {
            C460140HuL.LIZLLL(inboxStyleLIZJ, this.LIZJ);
        }
        Iterator<CharSequence> it = this.LJ.iterator();
        while (it.hasNext()) {
            C460140HuL.LIZ(inboxStyleLIZJ, it.next());
        }
    }
}
