package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HzB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463140HzB {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C463140HzB) {
            return CheckNpe.checkEqual(((C463140HzB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DeviceInfo:%s,%s,%s", LIZ());
    }

    public C463140HzB(String did, String clientId, String installId) {
        Intrinsics.checkNotNullParameter(did, "did");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(installId, "installId");
        this.LIZ = did;
        this.LIZIZ = clientId;
        this.LIZJ = installId;
    }
}
