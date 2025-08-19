package X;

import android.graphics.RadialGradient;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yjM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1872970yjM {
    public final RadialGradient LIZ;
    public final float LIZIZ;
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1872970yjM) {
            return CheckNpe.checkEqual(((C1872970yjM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RadialGradientDrawer$CacheData:%s,%s,%s", LIZ());
    }

    public C1872970yjM(RadialGradient latestResult, float f, float f2) {
        Intrinsics.checkNotNullParameter(latestResult, "latestResult");
        this.LIZ = latestResult;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
