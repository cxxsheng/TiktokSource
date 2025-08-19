package androidx.core.app;

import X.AbstractC1789160wYB;
import X.InterfaceC1789180wYD;
import android.app.PendingIntent;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes30.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC1789160wYB abstractC1789160wYB) throws Throwable {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        InterfaceC1789180wYD interfaceC1789180wYDLJIIL = remoteActionCompat.LIZ;
        if (abstractC1789160wYB.LJII(1)) {
            interfaceC1789180wYDLJIIL = abstractC1789160wYB.LJIIL();
        }
        remoteActionCompat.LIZ = (IconCompat) interfaceC1789180wYDLJIIL;
        CharSequence charSequenceLJI = remoteActionCompat.LIZIZ;
        if (abstractC1789160wYB.LJII(2)) {
            charSequenceLJI = abstractC1789160wYB.LJI();
        }
        remoteActionCompat.LIZIZ = charSequenceLJI;
        CharSequence charSequenceLJI2 = remoteActionCompat.LIZJ;
        if (abstractC1789160wYB.LJII(3)) {
            charSequenceLJI2 = abstractC1789160wYB.LJI();
        }
        remoteActionCompat.LIZJ = charSequenceLJI2;
        Parcelable parcelableLJIIJ = remoteActionCompat.LIZLLL;
        if (abstractC1789160wYB.LJII(4)) {
            parcelableLJIIJ = abstractC1789160wYB.LJIIJ();
        }
        remoteActionCompat.LIZLLL = (PendingIntent) parcelableLJIIJ;
        boolean zLJ = remoteActionCompat.LJ;
        if (abstractC1789160wYB.LJII(5)) {
            zLJ = abstractC1789160wYB.LJ();
        }
        remoteActionCompat.LJ = zLJ;
        boolean zLJ2 = remoteActionCompat.LJFF;
        if (abstractC1789160wYB.LJII(6)) {
            zLJ2 = abstractC1789160wYB.LJ();
        }
        remoteActionCompat.LJFF = zLJ2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC1789160wYB abstractC1789160wYB) throws Throwable {
        abstractC1789160wYB.getClass();
        IconCompat iconCompat = remoteActionCompat.LIZ;
        abstractC1789160wYB.LJIILIIL(1);
        abstractC1789160wYB.LJIJJLI(iconCompat);
        CharSequence charSequence = remoteActionCompat.LIZIZ;
        abstractC1789160wYB.LJIILIIL(2);
        abstractC1789160wYB.LJIILLIIL(charSequence);
        CharSequence charSequence2 = remoteActionCompat.LIZJ;
        abstractC1789160wYB.LJIILIIL(3);
        abstractC1789160wYB.LJIILLIIL(charSequence2);
        PendingIntent pendingIntent = remoteActionCompat.LIZLLL;
        abstractC1789160wYB.LJIILIIL(4);
        abstractC1789160wYB.LJIJI(pendingIntent);
        boolean z = remoteActionCompat.LJ;
        abstractC1789160wYB.LJIILIIL(5);
        abstractC1789160wYB.LJIILJJIL(z);
        boolean z2 = remoteActionCompat.LJFF;
        abstractC1789160wYB.LJIILIIL(6);
        abstractC1789160wYB.LJIILJJIL(z2);
    }
}
