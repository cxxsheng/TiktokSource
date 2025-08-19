package X;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.IconCompat;

/* renamed from: X.0HuE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C460070HuE extends NotificationCompat.Style {
    public IconCompat LJ;
    public IconCompat LJFF;
    public boolean LJI;
    public boolean LJII;

    @Override // androidx.core.app.NotificationCompat.Style
    public final String LJII() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }

    public static IconCompat LJIIL(Parcelable parcelable) {
        if (parcelable != null) {
            if (parcelable instanceof Icon) {
                return IconCompat.createFromIcon((Icon) parcelable);
            }
            if (parcelable instanceof Bitmap) {
                return IconCompat.createWithBitmap((Bitmap) parcelable);
            }
            return null;
        }
        return null;
    }

    @Override // androidx.core.app.NotificationCompat.Style
    public final void LIZLLL(Bundle bundle) {
        super.LIZLLL(bundle);
        bundle.remove("android.largeIcon.big");
        bundle.remove("android.picture");
        bundle.remove("android.pictureIcon");
        bundle.remove("android.showBigPictureWhenCollapsed");
    }

    @Override // androidx.core.app.NotificationCompat.Style
    public final void LJIIJJI(Bundle bundle) {
        IconCompat iconCompatLJIIL;
        super.LJIIJJI(bundle);
        if (bundle.containsKey("android.largeIcon.big")) {
            this.LJFF = LJIIL(bundle.getParcelable("android.largeIcon.big"));
            this.LJI = true;
        }
        Parcelable parcelable = bundle.getParcelable("android.picture");
        if (parcelable != null) {
            iconCompatLJIIL = LJIIL(parcelable);
        } else {
            iconCompatLJIIL = LJIIL(bundle.getParcelable("android.pictureIcon"));
        }
        this.LJ = iconCompatLJIIL;
        this.LJII = bundle.getBoolean("android.showBigPictureWhenCollapsed");
    }

    @Override // androidx.core.app.NotificationCompat.Style
    public final void LIZIZ(InterfaceC460120HuJ interfaceC460120HuJ) {
        Context context;
        Context context2;
        int i = Build.VERSION.SDK_INT;
        Notification.BigPictureStyle bigPictureStyleLIZJ = C460010Hu8.LIZJ(C460010Hu8.LIZIZ(((C1C9R) interfaceC460120HuJ).LIZIZ), this.LIZIZ);
        IconCompat iconCompat = this.LJ;
        if (iconCompat != null) {
            if (i >= 31) {
                if (interfaceC460120HuJ instanceof C1C9R) {
                    context2 = ((C1C9R) interfaceC460120HuJ).LIZ;
                } else {
                    context2 = null;
                }
                C460080HuF.LIZ(bigPictureStyleLIZJ, iconCompat.toIcon(context2));
            } else if (iconCompat.getType() == 1) {
                bigPictureStyleLIZJ = C460010Hu8.LIZ(bigPictureStyleLIZJ, this.LJ.getBitmap());
            }
        }
        if (this.LJI) {
            IconCompat iconCompat2 = this.LJFF;
            if (iconCompat2 == null) {
                C460010Hu8.LIZLLL(bigPictureStyleLIZJ, null);
            } else {
                if (interfaceC460120HuJ instanceof C1C9R) {
                    context = ((C1C9R) interfaceC460120HuJ).LIZ;
                } else {
                    context = null;
                }
                C460090HuG.LIZ(bigPictureStyleLIZJ, iconCompat2.toIcon(context));
            }
        }
        if (this.LIZLLL) {
            C460010Hu8.LJ(bigPictureStyleLIZJ, this.LIZJ);
        }
        if (i >= 31) {
            C460080HuF.LIZJ(bigPictureStyleLIZJ, this.LJII);
            C460080HuF.LIZIZ(bigPictureStyleLIZJ, null);
        }
    }
}
