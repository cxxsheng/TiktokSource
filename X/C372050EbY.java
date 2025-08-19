package X;

import androidx.compose.runtime.ParcelableSnapshotMutableState;

/* renamed from: X.0EbY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C372050EbY extends AbstractC372100Ebd {
    public final AbstractC372080Ebb<?> LIZ;
    public final ParcelableSnapshotMutableState LIZIZ;

    @Override // X.AbstractC372100Ebd
    public final boolean LIZ(AbstractC372080Ebb<?> abstractC372080Ebb) {
        if (abstractC372080Ebb == this.LIZ) {
            return true;
        }
        return false;
    }

    public C372050EbY(AbstractC372080Ebb<?> abstractC372080Ebb) {
        this.LIZ = abstractC372080Ebb;
        C388910F6o.LJIILIIL();
        this.LIZIZ = C388910F6o.LJ(null, C385960Exz.LIZ);
    }

    @Override // X.AbstractC372100Ebd
    public final Object LIZIZ(C372070Eba c372070Eba) {
        if (c372070Eba == this.LIZ) {
            T value = this.LIZIZ.getValue();
            if (value == 0) {
                return null;
            }
            return value;
        }
        "Check failed.".toString();
        throw new IllegalStateException("Check failed.");
    }
}
