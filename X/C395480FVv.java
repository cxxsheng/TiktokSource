package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FVv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395480FVv {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RefreshEvent:%s", this.LIZ);
    }

    public C395480FVv(String trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.LIZ = trigger;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C395480FVv)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C395480FVv) obj).LIZ}, new Object[]{this.LIZ});
    }
}
