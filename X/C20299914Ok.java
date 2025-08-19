package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14Ok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20299914Ok {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public C20299914Ok() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20299914Ok) {
            return CheckNpe.checkEqual(((C20299914Ok) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SubmitTextUi:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C20299914Ok(int i) {
        this(false, 8, 8);
    }

    public C20299914Ok(boolean z, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
