package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XxH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C869640XxH {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecallVideoEvent:%s", this.LIZ);
    }

    public C869640XxH(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.LIZ = awemeId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C869640XxH)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C869640XxH) obj).LIZ}, new Object[]{this.LIZ});
    }
}
