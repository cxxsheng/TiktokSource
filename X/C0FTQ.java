package X;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.unit.LayoutDirection;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FTQ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FTQ implements C0F6Z {
    public final String LIZIZ;
    public final ParcelableSnapshotMutableState LIZJ;

    public final int hashCode() {
        return this.LIZIZ.hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C0FTR LJ() {
        return (C0FTR) this.LIZJ.getValue();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append("(left=");
        sb.append(LJ().LIZ);
        sb.append(", top=");
        sb.append(LJ().LIZIZ);
        sb.append(", right=");
        sb.append(LJ().LIZJ);
        sb.append(", bottom=");
        sb.append(LJ().LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0F6Z
    public final int LIZ(InterfaceC371120Ea3 interfaceC371120Ea3) {
        return LJ().LIZLLL;
    }

    @Override // X.C0F6Z
    public final int LIZIZ(InterfaceC371120Ea3 interfaceC371120Ea3) {
        return LJ().LIZIZ;
    }

    public final void LJFF(C0FTR c0ftr) {
        this.LIZJ.setValue(c0ftr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0FTQ)) {
            return false;
        }
        return Intrinsics.areEqual(LJ(), ((C0FTQ) obj).LJ());
    }

    @Override // X.C0F6Z
    public final int LIZJ(InterfaceC371120Ea3 interfaceC371120Ea3, LayoutDirection layoutDirection) {
        return LJ().LIZJ;
    }

    @Override // X.C0F6Z
    public final int LIZLLL(InterfaceC371120Ea3 interfaceC371120Ea3, LayoutDirection layoutDirection) {
        return LJ().LIZ;
    }

    public C0FTQ(C0FTR c0ftr, String str) {
        this.LIZIZ = str;
        C388910F6o.LJIILIIL();
        this.LIZJ = C388910F6o.LJ(c0ftr, C385960Exz.LIZ);
    }
}
