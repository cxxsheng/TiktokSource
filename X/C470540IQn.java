package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IQn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470540IQn {
    public final Function0<Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScanCenterTabHintActions:%s", this.LIZ);
    }

    public C470540IQn(Function0<Unit> onTabHintShowFinish) {
        Intrinsics.checkNotNullParameter(onTabHintShowFinish, "onTabHintShowFinish");
        this.LIZ = onTabHintShowFinish;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C470540IQn)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C470540IQn) obj).LIZ}, new Object[]{this.LIZ});
    }
}
