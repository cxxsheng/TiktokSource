package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0WUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C828410WUy {
    public final CharSequence LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C828410WUy) {
            return CheckNpe.checkEqual(((C828410WUy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DialogBuilder$ContentTextInfo:%s,%s,%s,%s", LIZ());
    }

    public C828410WUy(CharSequence charSequence, String str, String str2, boolean z) {
        this.LIZ = charSequence;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = z;
    }
}
