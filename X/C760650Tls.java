package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760650Tls {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C760650Tls) {
            return CheckNpe.checkEqual(((C760650Tls) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIImageExpandUIComponent$ResourceFile:%s,%s,%s", LIZ());
    }

    public C760650Tls(String filePath, int i, int i2) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = filePath;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
