package X;

import android.os.Bundle;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0OaA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C625990OaA {
    public final InterfaceC625670OZe LIZ;
    public final Handler LIZIZ;
    public final boolean LIZJ;
    public int LJIIIIZZ;
    public ArrayList<Bundle> LIZLLL = new ArrayList<>();
    public ArrayList<Bundle> LJ = new ArrayList<>();
    public int LJFF = 0;
    public int LJI = 0;
    public final List<String> LJIIJ = new ArrayList();
    public boolean LJIIJJI = false;
    public boolean LJIIL = false;
    public boolean LJIILJJIL = false;
    public int LJIILL = 0;
    public final String LJII = "LiveStreamVideoCapture";
    public final String LJIIIZ = "LiveStreamVideoCapture";
    public final String LJIILIIL = "ADM";
    public final String LJIILLIIL = "ScreenWrapper";

    public final boolean LIZJ() {
        int i = this.LJIILL;
        if (this.LJIIJJI) {
            if (this.LJIIL) {
                this.LJIILL = 2;
            } else {
                this.LJIILL = 1;
            }
        } else if (this.LJIIL) {
            this.LJIILL = 2;
        } else {
            this.LJIILL = 0;
        }
        if (i != this.LJIILL) {
            return true;
        }
        return false;
    }

    public final void LJ() {
        if (this.LIZ != null) {
            ArrayList<Bundle> arrayList = new ArrayList<>();
            Bundle bundle = new Bundle();
            bundle.putInt("source", this.LJIILL);
            bundle.putString("name", this.LJIILIIL);
            arrayList.add(bundle);
            if (this.LJIILJJIL) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("source", 3);
                bundle2.putString("name", this.LJIILLIIL);
                arrayList.add(bundle2);
            }
            if (LIZ(this.LJ, arrayList)) {
                return;
            }
            this.LJ = arrayList;
            this.LIZ.onAudioCaptureChanged(arrayList);
        }
    }

    public final void LJFF() {
        if (this.LIZ != null) {
            ArrayList<Bundle> arrayList = new ArrayList<>();
            if (this.LJFF > 0) {
                Bundle bundle = new Bundle();
                bundle.putInt("source", this.LJFF);
                bundle.putString("name", this.LJII);
                arrayList.add(bundle);
            }
            if (this.LJIIIIZZ > 0) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("source", this.LJIIIIZZ);
                bundle2.putString("name", this.LJIIIZ);
                arrayList.add(bundle2);
            }
            Iterator it = ((ArrayList) this.LJIIJ).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Bundle bundle3 = new Bundle();
                bundle3.putInt("source", 10);
                bundle3.putString("name", str);
                arrayList.add(bundle3);
            }
            if (arrayList.isEmpty()) {
                Bundle bundle4 = new Bundle();
                bundle4.putInt("source", 0);
                bundle4.putString("name", this.LJII);
                arrayList.add(bundle4);
            }
            if (LIZ(this.LIZLLL, arrayList)) {
                return;
            }
            this.LIZLLL = arrayList;
            this.LIZ.onVideoCaptureChanged(arrayList);
        }
    }

    public final void LIZIZ(boolean z) {
        Handler handler = this.LIZIZ;
        if (handler != null) {
            handler.post(new RunnableC626010OaC(this, z));
        }
    }

    public final void LIZLLL(boolean z) {
        if (!this.LIZJ) {
            return;
        }
        if (z) {
            int i = this.LJFF;
            if (i == 4 || i == 3) {
                this.LJI = i;
                this.LJFF = 6;
                return;
            }
            return;
        }
        if (this.LJFF != 6) {
            return;
        }
        int i2 = this.LJI;
        if (i2 != 4 && i2 != 3) {
            return;
        }
        this.LJFF = i2;
        this.LJI = 0;
    }

    public static boolean LIZ(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.size() != arrayList2.size()) {
            return false;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            if (!((Bundle) arrayList.get(i)).toString().equals(((Bundle) arrayList2.get(i)).toString())) {
                return false;
            }
        }
        return true;
    }

    public C625990OaA(Handler handler, boolean z, InterfaceC625670OZe interfaceC625670OZe) {
        this.LIZIZ = handler;
        this.LIZ = interfaceC625670OZe;
        this.LIZJ = z;
    }
}
