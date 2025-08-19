package X;

import android.animation.TimeInterpolator;
import com.bytedance.ies.ugc.aha.util.AhaUtil;

/* renamed from: X.0kUe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325690kUe implements TimeInterpolator {
    public final float LIZ;

    public C1325690kUe() {
        AhaUtil.Companion.getClass();
        this.LIZ = C1865690yXc.LIZ(12.0f);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        float f2;
        if (f < 0.1f) {
            f2 = this.LIZ * f;
        } else if (f > 0.9f) {
            f2 = this.LIZ * (1 - f);
        } else {
            return this.LIZ;
        }
        return f2 / 0.1f;
    }
}
