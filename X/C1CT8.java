package X;

import android.graphics.drawable.Drawable;
import com.ss.android.widget.slider.ProgressListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1CT8, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CT8 {
    public final int LIZ;
    public C1CTI LIZJ;
    public C1CTB LIZLLL;
    public Drawable LJ;
    public C1CT6 LJFF;
    public C1CTJ LIZIZ = new C1CTJ() { // from class: X.1CTH
        @Override // X.C1CTJ
        public final void LIZ(C1CT8 c1ct8) {
        }
    };
    public final List<ProgressListener> LJI = new ArrayList();
    public boolean LJII = true;

    public final void LIZ(ProgressListener progressListener) {
        ((ArrayList) this.LJI).add(progressListener);
    }

    public C1CT8(int i) {
        this.LIZ = i;
    }

    public final void LIZIZ(float f, int i) {
        Iterator it = ((ArrayList) this.LJI).iterator();
        while (it.hasNext()) {
            ((ProgressListener) it.next()).LIZ(f, i);
        }
    }
}
