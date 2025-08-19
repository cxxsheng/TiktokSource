package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04m0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1237304m0 {
    public final Function0<Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReeditVideoDownloadAction:%s", this.LIZ);
    }

    public C1237304m0(Function0<Unit> cancel) {
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        this.LIZ = cancel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1237304m0)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1237304m0) obj).LIZ}, new Object[]{this.LIZ});
    }
}
