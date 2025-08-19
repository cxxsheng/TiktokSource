package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Icw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474830Icw {
    public final String LIZ;
    public final List<String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C474830Icw) {
            return CheckNpe.checkEqual(((C474830Icw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeatureCenterService$PageContentResult:%s,%s", LIZ());
    }

    public C474830Icw(String text, List<String> src) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(src, "src");
        this.LIZ = text;
        this.LIZIZ = src;
    }
}
