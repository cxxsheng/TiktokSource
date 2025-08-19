package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZCI, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZCI {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RequestMobParamViewModel$Key:%s", this.LIZ);
    }

    public C0ZCI(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this.LIZ = tabType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ZCI)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0ZCI) obj).LIZ}, new Object[]{this.LIZ});
    }
}
