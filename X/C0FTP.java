package X;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0FTP, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FTP implements C0F6Z {
    public final int LIZIZ;
    public final String LIZJ;
    public final ParcelableSnapshotMutableState LIZLLL;
    public final ParcelableSnapshotMutableState LJ;

    public final int hashCode() {
        return this.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Insets LJ() {
        return (Insets) this.LIZLLL.getValue();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append('(');
        sb.append(LJ().left);
        sb.append(", ");
        sb.append(LJ().top);
        sb.append(", ");
        sb.append(LJ().right);
        sb.append(", ");
        sb.append(LJ().bottom);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0F6Z
    public final int LIZ(InterfaceC371120Ea3 interfaceC371120Ea3) {
        return LJ().bottom;
    }

    @Override // X.C0F6Z
    public final int LIZIZ(InterfaceC371120Ea3 interfaceC371120Ea3) {
        return LJ().top;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C0FTP) && this.LIZIZ == ((C0FTP) obj).LIZIZ) {
            return true;
        }
        return false;
    }

    @Override // X.C0F6Z
    public final int LIZJ(InterfaceC371120Ea3 interfaceC371120Ea3, LayoutDirection layoutDirection) {
        return LJ().right;
    }

    @Override // X.C0F6Z
    public final int LIZLLL(InterfaceC371120Ea3 interfaceC371120Ea3, LayoutDirection layoutDirection) {
        return LJ().left;
    }

    public C0FTP(int i, String str) {
        this.LIZIZ = i;
        this.LIZJ = str;
        Insets insets = Insets.LIZ;
        C388910F6o.LJIILIIL();
        this.LIZLLL = C388910F6o.LJ(insets, C385960Exz.LIZ);
        Boolean bool = Boolean.TRUE;
        C388910F6o.LJIILIIL();
        this.LJ = C388910F6o.LJ(bool, C385960Exz.LIZ);
    }

    public final void LJFF(WindowInsetsCompat windowInsetsCompat, int i) {
        if (i == 0 || (i & this.LIZIZ) != 0) {
            this.LIZLLL.setValue(windowInsetsCompat.getInsets(this.LIZIZ));
            this.LJ.setValue(Boolean.valueOf(windowInsetsCompat.isVisible(this.LIZIZ)));
        }
    }
}
