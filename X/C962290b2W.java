package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b2W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962290b2W {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962290b2W) {
            return CheckNpe.checkEqual(((C962290b2W) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LocationResult:%s,%s", LIZ());
    }

    public C962290b2W(String cityCode, String city) {
        Intrinsics.checkNotNullParameter(cityCode, "cityCode");
        Intrinsics.checkNotNullParameter(city, "city");
        this.LIZ = cityCode;
        this.LIZIZ = city;
    }
}
