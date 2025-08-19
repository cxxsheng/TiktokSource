package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mGM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393710mGM {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1393710mGM) {
            return CheckNpe.checkEqual(((C1393710mGM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BeautySequence:%s,%s", LIZ());
    }

    public C1393710mGM(String effectId, int i) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        this.LIZ = effectId;
        this.LIZIZ = i;
    }
}
