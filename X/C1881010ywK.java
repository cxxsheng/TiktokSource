package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ywK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1881010ywK {
    public final C1881000ywJ LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RtcSEIByteBufferEvent:%s", this.LIZ);
    }

    public C1881010ywK(C1881000ywJ data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1881010ywK)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1881010ywK) obj).LIZ}, new Object[]{this.LIZ});
    }
}
