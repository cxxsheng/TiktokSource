package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969650bEO {
    public final String LIZ;
    public final boolean LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C969650bEO) {
            return CheckNpe.checkEqual(((C969650bEO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("YataConfirmAlertConfig$IconImageInfo:%s,%s,%s,%s", LIZ());
    }

    public C969650bEO(boolean z, String iconImage, float f, float f2) {
        Intrinsics.checkNotNullParameter(iconImage, "iconImage");
        this.LIZ = iconImage;
        this.LIZIZ = z;
        this.LIZJ = f;
        this.LIZLLL = f2;
    }
}
