package X;

import android.content.Context;

/* renamed from: X.1CTD, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CTD extends C1CTA {
    @Override // X.C1CTA, X.C1CTE
    public final int LIZ(Context context, float f, float f2) {
        int iLIZ = super.LIZ(context, f, f2);
        if (iLIZ == 1) {
            if ((Math.abs(f2) / Math.abs(f)) * 45.0f > 20) {
                return -1;
            }
            return 1;
        }
        return iLIZ;
    }
}
