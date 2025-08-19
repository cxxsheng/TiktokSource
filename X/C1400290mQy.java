package X;

import android.graphics.LinearGradient;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400290mQy {
    public final LinearGradient LIZ;
    public final float LIZIZ;
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1400290mQy) {
            return CheckNpe.checkEqual(((C1400290mQy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LineaGradientDrawer$CacheData:%s,%s,%s", LIZ());
    }

    public C1400290mQy(LinearGradient latestResult, float f, float f2) {
        Intrinsics.checkNotNullParameter(latestResult, "latestResult");
        this.LIZ = latestResult;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
