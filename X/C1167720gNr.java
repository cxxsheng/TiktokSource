package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gNr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167720gNr {
    public static void LIZ(View view, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1167730gNs c1167730gNs = new C1167730gNs();
        c1167730gNs.LJFF[0] = i;
        c1167730gNs.LJII = 0;
        c1167730gNs.LIZ = i2;
        c1167730gNs.LIZIZ = i3;
        c1167730gNs.LIZJ = i4;
        c1167730gNs.LIZLLL = 0;
        c1167730gNs.LJ = i5;
        C04AS c04asLIZ = c1167730gNs.LIZ();
        view.setLayerType(1, null);
        ViewCompat.setBackground(view, c04asLIZ);
    }
}
