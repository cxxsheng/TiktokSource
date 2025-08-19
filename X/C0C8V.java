package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C8V, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C8V {
    public final String LIZ;

    public C0C8V() {
        this("");
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VoiceTalkRtcAdvanceLinkSuccessEvent:%s", this.LIZ);
    }

    public C0C8V(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0C8V)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0C8V) obj).LIZ}, new Object[]{this.LIZ});
    }
}
