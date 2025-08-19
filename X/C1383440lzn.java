package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lzn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383440lzn {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1383440lzn) {
            return CheckNpe.checkEqual(((C1383440lzn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabItemLottieConfig:%s,%s,%s", LIZ());
    }

    public C1383440lzn(String fileName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.LIZ = fileName;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
