package X;

import android.content.Context;
import com.relax.relaxui.RelaxUIBody;

/* renamed from: X.1Eha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2292511Eha implements C1I0B {
    public static boolean LIZIZ;
    public RelaxUIBody LIZ;

    @Override // X.C1I0B
    public final void LIZJ(AbstractC950900ak9 abstractC950900ak9) {
    }

    @Override // X.C1I0B
    public final void onEnterBackground() {
        RelaxUIBody relaxUIBody = this.LIZ;
        if (relaxUIBody != null) {
            relaxUIBody.getClass();
        }
    }

    @Override // X.C1I0B
    public final void onEnterForeground() {
        RelaxUIBody relaxUIBody = this.LIZ;
        if (relaxUIBody != null) {
            relaxUIBody.getClass();
        }
    }

    @Override // X.C1I0B
    public final void onDestroy() {
        RelaxUIBody relaxUIBody = this.LIZ;
        if (relaxUIBody != null) {
            relaxUIBody.LJIIIIZZ();
            this.LIZ = null;
        }
    }

    @Override // X.C1I0B
    public final void LIZ(long j) {
        RelaxUIBody relaxUIBody = this.LIZ;
        if (relaxUIBody != null) {
            relaxUIBody.LJII(j);
        }
    }

    @Override // X.C1I0B
    public final RelaxUIBody LIZIZ(Context context, Object obj) {
        C947650aeu c947650aeu;
        RelaxUIBody relaxUIBody = this.LIZ;
        if (relaxUIBody != null) {
            relaxUIBody.LJIIIIZZ();
        }
        if (obj instanceof C947650aeu) {
            c947650aeu = (C947650aeu) obj;
        } else {
            c947650aeu = new C947650aeu();
        }
        RelaxUIBody relaxUIBody2 = new RelaxUIBody(context, c947650aeu);
        this.LIZ = relaxUIBody2;
        relaxUIBody2.setRenderRelaxUI(this);
        return this.LIZ;
    }
}
