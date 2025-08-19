package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0TxH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767720TxH {
    public final boolean LIZ;
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C767720TxH) {
            return CheckNpe.checkEqual(((C767720TxH) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnifyEditorPanelState:%s,%s", LIZIZ());
    }

    public C767720TxH(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }

    public static C767720TxH LIZ(C767720TxH c767720TxH, boolean z, int i, int i2) {
        if ((i2 & 1) != 0) {
            z = c767720TxH.LIZ;
        }
        if ((i2 & 2) != 0) {
            i = c767720TxH.LIZIZ;
        }
        c767720TxH.getClass();
        return new C767720TxH(z, i);
    }
}
