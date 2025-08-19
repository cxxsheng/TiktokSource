package X;

import com.bytedance.gkfs.io.GkFSError;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1BqK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221491BqK {
    public static final C2221491BqK LIZLLL = new C2221491BqK(true, null, GkFSError.NO_ERROR);
    public final boolean LIZ;
    public final Throwable LIZIZ;
    public final GkFSError LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2221491BqK) {
            return CheckNpe.checkEqual(((C2221491BqK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GkFSStatus:%s,%s,%s", LIZ());
    }

    public C2221491BqK(boolean z, Throwable th, GkFSError gkFSError) {
        this.LIZ = z;
        this.LIZIZ = th;
        this.LIZJ = gkFSError;
    }
}
