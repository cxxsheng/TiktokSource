package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03BV, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03BV {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03BV) {
            return CheckNpe.checkEqual(((C03BV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UploadSDKLog:%s,%s,%s", LIZ());
    }

    public C03BV(int i, int i2, String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = info;
    }
}
