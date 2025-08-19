package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vdc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754090vdc {
    public final String LIZ;
    public final String LIZIZ;
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1754090vdc) {
            return CheckNpe.checkEqual(((C1754090vdc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SampleConfig:%s,%s,%s", LIZ());
    }

    public C1754090vdc(String mobKey, String slardarSampleKey, float f) {
        Intrinsics.checkNotNullParameter(mobKey, "mobKey");
        Intrinsics.checkNotNullParameter(slardarSampleKey, "slardarSampleKey");
        this.LIZ = mobKey;
        this.LIZIZ = slardarSampleKey;
        this.LIZJ = f;
    }
}
