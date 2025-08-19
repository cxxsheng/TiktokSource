package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04mM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1239504mM {
    public final Function0<Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelectFrameVideoDownloadActions:%s", this.LIZ);
    }

    public C1239504mM(Function0<Unit> cancel) {
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        this.LIZ = cancel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1239504mM)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1239504mM) obj).LIZ}, new Object[]{this.LIZ});
    }
}
