package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14Ol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20300014Ol implements C0G8I {
    public final boolean LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20300014Ol) {
            return CheckNpe.checkEqual(((C20300014Ol) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CollectState:%s,%s", LIZ());
    }

    @Override // X.C0G8I
    public final boolean getState() {
        return this.LIZ;
    }

    public C20300014Ol(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
