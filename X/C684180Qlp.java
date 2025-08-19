package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qlp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684180Qlp {
    public final Function0<Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScanFlashLightActions:%s", this.LIZ);
    }

    public C684180Qlp(Function0<Unit> onLightClick) {
        Intrinsics.checkNotNullParameter(onLightClick, "onLightClick");
        this.LIZ = onLightClick;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C684180Qlp)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C684180Qlp) obj).LIZ}, new Object[]{this.LIZ});
    }
}
