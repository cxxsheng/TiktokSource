package X;

import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1DZq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262231DZq implements C039G {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public IProfileTabVisibleListener.VisibleChangeType LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2262231DZq) {
            return CheckNpe.checkEqual(((C2262231DZq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnPostTabVisibleChange:%s,%s", LIZ());
    }

    public C2262231DZq(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
