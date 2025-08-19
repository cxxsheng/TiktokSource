package X;

import com.facebook.keyframes.model.keyframedmodels.KeyFramedGradient;

/* renamed from: X.1ERS, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ERS {
    public final KeyFramedGradient LIZ;
    public final KeyFramedGradient LIZIZ;

    public C1ERS(C1ERR c1err, C1ERR c1err2) {
        boolean z;
        if (c1err != null) {
            z = true;
        } else {
            z = false;
        }
        C1ERJ.LIZ(c1err, "color_start", z);
        this.LIZ = new KeyFramedGradient(c1err.LIZ, c1err.LIZIZ, KeyFramedGradient.Position.START);
        C1ERJ.LIZ(c1err2, "color_end", c1err2 != null);
        this.LIZIZ = new KeyFramedGradient(c1err2.LIZ, c1err2.LIZIZ, KeyFramedGradient.Position.END);
    }
}
