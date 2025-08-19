package X;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.ViewPropertyAnimatorCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1CKp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2232841CKp {
    public Interpolator LIZJ;
    public InterfaceC2232881CKt LIZLLL;
    public boolean LJ;
    public long LIZIZ = -1;
    public final C2232861CKr LJFF = new C2232731CKe() { // from class: X.1CKr
        public boolean LIZ;
        public int LIZIZ;

        @Override // X.C2232731CKe, X.InterfaceC2232881CKt
        public final void onAnimationStart() {
            if (this.LIZ) {
                return;
            }
            this.LIZ = true;
            InterfaceC2232881CKt interfaceC2232881CKt = this.LIZJ.LIZLLL;
            if (interfaceC2232881CKt != null) {
                interfaceC2232881CKt.onAnimationStart();
            }
        }

        @Override // X.InterfaceC2232881CKt
        public final void LIZ(View view) {
            int i = this.LIZIZ + 1;
            this.LIZIZ = i;
            if (i == this.LIZJ.LIZ.size()) {
                InterfaceC2232881CKt interfaceC2232881CKt = this.LIZJ.LIZLLL;
                if (interfaceC2232881CKt != null) {
                    interfaceC2232881CKt.LIZ(null);
                }
                this.LIZIZ = 0;
                this.LIZ = false;
                this.LIZJ.LJ = false;
            }
        }
    };
    public final ArrayList<ViewPropertyAnimatorCompat> LIZ = new ArrayList<>();

    public final void LIZ() {
        if (!this.LJ) {
            return;
        }
        Iterator<ViewPropertyAnimatorCompat> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        this.LJ = false;
    }

    public final void LIZIZ() {
        if (this.LJ) {
            return;
        }
        Iterator<ViewPropertyAnimatorCompat> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ViewPropertyAnimatorCompat next = it.next();
            long j = this.LIZIZ;
            if (j >= 0) {
                next.setDuration(j);
            }
            Interpolator interpolator = this.LIZJ;
            if (interpolator != null) {
                next.setInterpolator(interpolator);
            }
            if (this.LIZLLL != null) {
                next.setListener(this.LJFF);
            }
            next.start();
        }
        this.LJ = true;
    }
}
