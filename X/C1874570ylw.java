package X;

import android.graphics.LinearGradient;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ylw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1874570ylw {
    public final LinearGradient LIZ;
    public final double LIZIZ;
    public final double LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1874570ylw) {
            return CheckNpe.checkEqual(((C1874570ylw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LineaGradientDrawer$CacheData:%s,%s,%s", LIZ());
    }

    public C1874570ylw(LinearGradient linGradient, double d, double d2) {
        Intrinsics.checkNotNullParameter(linGradient, "linGradient");
        this.LIZ = linGradient;
        this.LIZIZ = d;
        this.LIZJ = d2;
    }
}
