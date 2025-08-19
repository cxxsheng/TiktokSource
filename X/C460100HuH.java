package X;

import android.app.Notification;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;

/* renamed from: X.0HuH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C460100HuH extends NotificationCompat.Style {
    public CharSequence LJ;

    @Override // androidx.core.app.NotificationCompat.Style
    public final String LJII() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }

    @Override // androidx.core.app.NotificationCompat.Style
    public final void LIZ(Bundle bundle) {
        super.LIZ(bundle);
    }

    @Override // androidx.core.app.NotificationCompat.Style
    public final void LIZLLL(Bundle bundle) {
        super.LIZLLL(bundle);
        bundle.remove("android.bigText");
    }

    @Override // androidx.core.app.NotificationCompat.Style
    public final void LJIIJJI(Bundle bundle) {
        super.LJIIJJI(bundle);
        this.LJ = bundle.getCharSequence("android.bigText");
    }

    @Override // androidx.core.app.NotificationCompat.Style
    public final void LIZIZ(InterfaceC460120HuJ interfaceC460120HuJ) {
        Notification.BigTextStyle bigTextStyleLIZ = C460110HuI.LIZ(C460110HuI.LIZJ(C460110HuI.LIZIZ(((C1C9R) interfaceC460120HuJ).LIZIZ), this.LIZIZ), this.LJ);
        if (this.LIZLLL) {
            C460110HuI.LIZLLL(bigTextStyleLIZ, this.LIZJ);
        }
    }
}
