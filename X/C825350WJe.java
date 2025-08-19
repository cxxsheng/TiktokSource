package X;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WJe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C825350WJe extends AbstractC825440WJn {
    public final int LJIILJJIL;
    public String LJIILL = "";

    @Override // X.AbstractC825440WJn
    public final int LIZLLL() {
        return 6000;
    }

    @Override // X.AbstractC825440WJn
    public final String LJFF() {
        return "verify";
    }

    @Override // X.AbstractC825440WJn
    public final int LJI() {
        return 2;
    }

    @Override // X.AbstractC825440WJn
    public final boolean LIZIZ() {
        if (Intrinsics.areEqual("live_h5", this.LJIIL)) {
            return C0WL7.LJ();
        }
        C825650WKi c825650WKi = C825650WKi.LIZ;
        return C825650WKi.LJIIIIZZ();
    }

    @Override // X.AbstractC825440WJn
    public final String LJIIIIZZ() {
        if (TextUtils.isEmpty(this.LJIILL)) {
            return String.valueOf(this.LJIILJJIL);
        }
        return this.LJIILL;
    }

    public C825350WJe(int i) {
        this.LJIILJJIL = i;
    }

    @Override // X.AbstractC825440WJn
    public final void LIZ(StringBuilder queryBuilder) {
        Intrinsics.checkNotNullParameter(queryBuilder, "queryBuilder");
        int i = this.LJIILJJIL;
        if (i != 0) {
            C0WJV.LIZIZ(queryBuilder, i, "challenge_code");
        }
        C825650WKi c825650WKi = C825650WKi.LIZ;
        C0WJV.LIZIZ(queryBuilder, C825650WKi.LJII(), "use_dialog_size_v2");
    }
}
