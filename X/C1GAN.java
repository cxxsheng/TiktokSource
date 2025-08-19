package X;

import com.ss.android.ugc.aweme.location.model.AVLocationBundle;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1GAN, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GAN implements C1A0U {
    public final /* synthetic */ Ref.IntRef LIZ;
    public final /* synthetic */ C1GAH LIZIZ;
    public final /* synthetic */ int LIZJ;

    @Override // X.C1A0U
    public final void LIZIZ() {
        this.LIZ.element = 3;
        this.LIZIZ.LJFF(this.LIZJ, 3, null);
    }

    @Override // X.C1A0U
    public final void LIZ(AVLocationBundle aVLocationBundle) {
        int i;
        Ref.IntRef intRef = this.LIZ;
        if (aVLocationBundle != null) {
            i = 0;
        } else {
            i = 3;
        }
        intRef.element = i;
        this.LIZIZ.LJFF(this.LIZJ, i, aVLocationBundle);
    }

    public C1GAN(Ref.IntRef intRef, C1GAH c1gah, int i) {
        this.LIZ = intRef;
        this.LIZIZ = c1gah;
        this.LIZJ = i;
    }
}
