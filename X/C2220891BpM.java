package X;

import android.app.Notification;
import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;

/* renamed from: X.1BpM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220891BpM {
    public final String LIZ;
    public final CharSequence LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final Uri LJI;
    public final AudioAttributes LJII;
    public final boolean LJIIIIZZ;
    public final int LJIIIZ;
    public final boolean LJIIJ;
    public final long[] LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;

    public final NotificationChannel LIZ() {
        String str;
        String str2;
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            return null;
        }
        NotificationChannel notificationChannelLIZJ = C2220901BpN.LIZJ(this.LIZ, this.LIZIZ, this.LIZJ);
        C2220901BpN.LJIILL(notificationChannelLIZJ, this.LIZLLL);
        C2220901BpN.LJIILLIIL(notificationChannelLIZJ, this.LJ);
        C2220901BpN.LJIJ(notificationChannelLIZJ, this.LJFF);
        C2220901BpN.LJIJI(notificationChannelLIZJ, this.LJI, this.LJII);
        C2220901BpN.LIZLLL(notificationChannelLIZJ, this.LJIIIIZZ);
        C2220901BpN.LJIIZILJ(notificationChannelLIZJ, this.LJIIIZ);
        C2220901BpN.LJIJJ(notificationChannelLIZJ, this.LJIIJJI);
        C2220901BpN.LJ(notificationChannelLIZJ, this.LJIIJ);
        if (i >= 30 && (str = this.LJIIL) != null && (str2 = this.LJIILIIL) != null) {
            C2220881BpL.LIZLLL(notificationChannelLIZJ, str, str2);
        }
        return notificationChannelLIZJ;
    }

    public C2220891BpM(NotificationChannel notificationChannel) {
        String strLJIIIIZZ = C2220901BpN.LJIIIIZZ(notificationChannel);
        int iLJIIIZ = C2220901BpN.LJIIIZ(notificationChannel);
        this.LJFF = true;
        this.LJI = Settings.System.DEFAULT_NOTIFICATION_URI;
        strLJIIIIZZ.getClass();
        this.LIZ = strLJIIIIZZ;
        this.LIZJ = iLJIIIZ;
        this.LJII = Notification.AUDIO_ATTRIBUTES_DEFAULT;
        this.LIZIZ = C2220901BpN.LJIIL(notificationChannel);
        this.LIZLLL = C2220901BpN.LJI(notificationChannel);
        this.LJ = C2220901BpN.LJII(notificationChannel);
        this.LJFF = C2220901BpN.LIZIZ(notificationChannel);
        this.LJI = C2220901BpN.LJIILIIL(notificationChannel);
        this.LJII = C2220901BpN.LJFF(notificationChannel);
        this.LJIIIIZZ = C2220901BpN.LJIJJLI(notificationChannel);
        this.LJIIIZ = C2220901BpN.LJIIJ(notificationChannel);
        this.LJIIJ = C2220901BpN.LJIL(notificationChannel);
        this.LJIIJJI = C2220901BpN.LJIILJJIL(notificationChannel);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.LJIIL = C2220881BpL.LIZIZ(notificationChannel);
            this.LJIILIIL = C2220881BpL.LIZ(notificationChannel);
        }
        C2220901BpN.LIZ(notificationChannel);
        C2220901BpN.LJIIJJI(notificationChannel);
        if (i >= 29) {
            C2215461Bgb.LIZ(notificationChannel);
            if (i >= 30) {
                C2220881BpL.LIZJ(notificationChannel);
            }
        }
    }
}
