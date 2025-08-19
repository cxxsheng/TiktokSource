package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C8z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C313100C8z {
    public final String LIZ;

    public C313100C8z() {
        this("");
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VoiceTalkLiveClientInitSuccessEvent:%s", this.LIZ);
    }

    public C313100C8z(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C313100C8z)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C313100C8z) obj).LIZ}, new Object[]{this.LIZ});
    }
}
