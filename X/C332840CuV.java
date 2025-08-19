package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CuV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C332840CuV extends AbstractC333320CvH {
    @Override // X.AbstractC333320CvH
    public final boolean LIZ(int i) {
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C332840CuV(View view, boolean z, boolean z2, boolean z3, int i) {
        boolean z4 = z3;
        boolean z5 = (i & 8) != 0 ? true : z2;
        z4 = (i & 16) != 0 ? false : z4;
        Intrinsics.checkNotNullParameter(view, "view");
        super(view, new C333310CvG(z, 0, true, z4, z5, 24));
    }
}
