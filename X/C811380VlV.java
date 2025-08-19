package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VlV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C811380VlV {
    public final CharSequence LIZ;
    public final CharSequence LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C811380VlV) {
            return CheckNpe.checkEqual(((C811380VlV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EcomPendantExtendAreaShowModel:%s,%s,%s,%s", LIZ());
    }

    public C811380VlV(CharSequence title, CharSequence subTitle, int i, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        this.LIZ = title;
        this.LIZIZ = subTitle;
        this.LIZJ = i;
        this.LIZLLL = z;
    }
}
