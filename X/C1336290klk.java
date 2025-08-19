package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0klk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336290klk {
    public final FlashMobInfoStruct LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1336290klk) {
            return CheckNpe.checkEqual(((C1336290klk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FlashMobCollectEvent:%s,%s", LIZ());
    }

    public C1336290klk(FlashMobInfoStruct flashMobInfoStruct, boolean z) {
        Intrinsics.checkNotNullParameter(flashMobInfoStruct, "flashMobInfoStruct");
        this.LIZ = flashMobInfoStruct;
        this.LIZIZ = z;
    }
}
