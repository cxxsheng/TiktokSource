package X;

import android.content.res.ColorStateList;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05LB, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05LB {
    public final ColorStateList LIZ;
    public final ColorStateList LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C05LB) {
            return CheckNpe.checkEqual(((C05LB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ThemedColorList:%s,%s", LIZ());
    }

    public C05LB(ColorStateList dayColorList, ColorStateList nightColorList) {
        Intrinsics.checkNotNullParameter(dayColorList, "dayColorList");
        Intrinsics.checkNotNullParameter(nightColorList, "nightColorList");
        this.LIZ = dayColorList;
        this.LIZIZ = nightColorList;
    }
}
