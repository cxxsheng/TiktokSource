package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vaJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752040vaJ {
    public final int LIZ;
    public final CharSequence LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1752040vaJ) {
            return CheckNpe.checkEqual(((C1752040vaJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ArtistTextView$MaxLinesInfo:%s,%s", LIZ());
    }

    public C1752040vaJ(int i, CharSequence displayText) {
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        this.LIZ = i;
        this.LIZIZ = displayText;
    }
}
