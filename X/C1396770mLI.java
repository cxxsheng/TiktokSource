package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mLI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396770mLI {
    public final boolean LIZ;
    public final CharSequence LIZIZ;
    public final CharSequence LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1396770mLI) {
            return CheckNpe.checkEqual(((C1396770mLI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedDetailInspireLoraUgcDescriptionLayout$TruncateModel:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1396770mLI() {
        this("", "", false);
    }

    public C1396770mLI(CharSequence upperText, CharSequence belowText, boolean z) {
        Intrinsics.checkNotNullParameter(upperText, "upperText");
        Intrinsics.checkNotNullParameter(belowText, "belowText");
        this.LIZ = z;
        this.LIZIZ = upperText;
        this.LIZJ = belowText;
    }
}
