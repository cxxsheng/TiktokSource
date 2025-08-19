package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Eq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20274514Eq {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LyricPreloadManager$LyricPreloadNecInfo:%s", this.LIZ);
    }

    public C20274514Eq(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.LIZ = awemeId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20274514Eq)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C20274514Eq) obj).LIZ}, new Object[]{this.LIZ});
    }
}
