package X;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.core.app.RemoteInput;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.1C9S, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C9S {
    public final IconCompat LIZ;
    public final CharSequence LIZIZ;
    public final PendingIntent LIZJ;
    public boolean LIZLLL;
    public final Bundle LJ;
    public ArrayList<RemoteInput> LJFF;
    public int LJI;
    public final boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    public final NotificationCompat.Action LIZ() {
        RemoteInput[] remoteInputArr;
        CharSequence[] charSequenceArr;
        Set<String> set;
        if (this.LJIIIIZZ && this.LIZJ == null) {
            throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<RemoteInput> arrayList3 = this.LJFF;
        if (arrayList3 != null) {
            Iterator<RemoteInput> it = arrayList3.iterator();
            while (it.hasNext()) {
                RemoteInput next = it.next();
                if (!next.LIZLLL && (((charSequenceArr = next.LIZJ) == null || charSequenceArr.length == 0) && (set = next.LJI) != null && !set.isEmpty())) {
                    arrayList.add(next);
                } else {
                    arrayList2.add(next);
                }
            }
        }
        RemoteInput[] remoteInputArr2 = null;
        if (arrayList.isEmpty()) {
            remoteInputArr = null;
        } else {
            remoteInputArr = (RemoteInput[]) arrayList.toArray(new RemoteInput[arrayList.size()]);
        }
        if (!arrayList2.isEmpty()) {
            remoteInputArr2 = (RemoteInput[]) arrayList2.toArray(new RemoteInput[arrayList2.size()]);
        }
        return new NotificationCompat.Action(this.LIZ, this.LIZIZ, this.LIZJ, this.LJ, remoteInputArr2, remoteInputArr, this.LIZLLL, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ);
    }

    public C1C9S(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
        this(iconCompat, charSequence, pendingIntent, new Bundle());
    }

    public C1C9S(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        this(i != 0 ? IconCompat.createWithResource(null, "", i) : null, charSequence, pendingIntent, new Bundle());
    }

    public C1C9S(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle) {
        this.LIZLLL = true;
        this.LJII = true;
        this.LIZ = iconCompat;
        this.LIZIZ = NotificationCompat.Builder.limitCharSequenceLength(charSequence);
        this.LIZJ = pendingIntent;
        this.LJ = bundle;
        this.LJFF = null;
        this.LIZLLL = true;
        this.LJI = 0;
        this.LJII = true;
        this.LJIIIIZZ = false;
        this.LJIIIZ = false;
    }
}
