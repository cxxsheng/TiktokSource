package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15gY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20625515gY {
    public final double LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20625515gY) {
            return CheckNpe.checkEqual(((C20625515gY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RVItemExposureConfig:%s,%s", LIZ());
    }

    public C20625515gY() {
        this(0.0d, "poi_nested_scroll_pingback");
    }

    public C20625515gY(double d, String noticeName) {
        Intrinsics.checkNotNullParameter(noticeName, "noticeName");
        this.LIZ = d;
        this.LIZIZ = noticeName;
    }
}
