package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Icx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474840Icx {
    public final int LIZ;
    public final C474670Icg LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C474840Icx) {
            return CheckNpe.checkEqual(((C474840Icx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeatureCenterServiceImpl$BitmapQrCodeCacheDate:%s,%s", LIZ());
    }

    public C474840Icx(int i, C474670Icg cacheValue) {
        Intrinsics.checkNotNullParameter(cacheValue, "cacheValue");
        this.LIZ = i;
        this.LIZIZ = cacheValue;
    }
}
