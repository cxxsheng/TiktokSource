package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0azn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960600azn {
    public final long LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960600azn) {
            return CheckNpe.checkEqual(((C960600azn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GiftMVIVerticalListViewModel$SelectedGiftInfo:%s,%s,%s", LIZ());
    }

    public C960600azn(long j, int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = source;
    }
}
