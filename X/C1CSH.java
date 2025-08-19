package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CSH, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CSH {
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
        if (obj instanceof C1CSH) {
            return CheckNpe.checkEqual(((C1CSH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerHeaderLoraUgcDescriptionLayout$TruncateModel:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1CSH(String str, int i) {
        this((i & 2) != 0 ? "" : str, (i & 4) == 0 ? null : "", false);
    }

    public C1CSH(CharSequence upperText, CharSequence belowText, boolean z) {
        Intrinsics.checkNotNullParameter(upperText, "upperText");
        Intrinsics.checkNotNullParameter(belowText, "belowText");
        this.LIZ = z;
        this.LIZIZ = upperText;
        this.LIZJ = belowText;
    }
}
