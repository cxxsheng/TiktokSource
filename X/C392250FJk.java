package X;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.node.LayoutNode;

/* renamed from: X.0FJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392250FJk {
    public final LayoutNode LIZ;
    public final ParcelableSnapshotMutableState LIZIZ;

    public final C0FH2 LIZ() {
        C0FH2 c0fh2 = (C0FH2) this.LIZIZ.getValue();
        if (c0fh2 != null) {
            return c0fh2;
        }
        "Intrinsic size is queried but there is no measure policy in place.".toString();
        throw new IllegalStateException("Intrinsic size is queried but there is no measure policy in place.");
    }

    public C392250FJk(LayoutNode layoutNode) {
        this.LIZ = layoutNode;
        C388910F6o.LJIILIIL();
        this.LIZIZ = C388910F6o.LJ(null, C385960Exz.LIZ);
    }
}
