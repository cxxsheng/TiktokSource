package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l5a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1348590l5a {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1348590l5a) {
            return CheckNpe.checkEqual(((C1348590l5a) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GradientLunaBg:%s,%s", LIZ());
    }

    public C1348590l5a(String bottomColor, String topColor) {
        Intrinsics.checkNotNullParameter(bottomColor, "bottomColor");
        Intrinsics.checkNotNullParameter(topColor, "topColor");
        this.LIZ = bottomColor;
        this.LIZIZ = topColor;
    }
}
