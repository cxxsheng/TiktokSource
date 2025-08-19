package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0joB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299360joB {
    public final String LIZ = "homepage_playlet_stream";

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayletSingleTabFirstFrameEvent:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1299360joB)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1299360joB) obj).LIZ}, new Object[]{this.LIZ});
    }
}
