package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04OV, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04OV {
    public final String LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C04OV) {
            return CheckNpe.checkEqual(((C04OV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReplaceExtra:%s,%s,%s", LIZ());
    }

    public C04OV(String replaceUrl) {
        Intrinsics.checkNotNullParameter(replaceUrl, "replaceUrl");
        this.LIZ = replaceUrl;
        this.LIZIZ = true;
        this.LIZJ = false;
    }
}
