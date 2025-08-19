package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vkW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758370vkW implements InterfaceC19675511ri {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758370vkW) {
            return CheckNpe.checkEqual(((C1758370vkW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ParentFullscreenScrollIntent:%s,%s", LIZ());
    }

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return this.LIZIZ;
    }

    public C1758370vkW(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
