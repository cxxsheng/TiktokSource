package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZIh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901560ZIh {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DefaultConfigKey:%s", this.LIZ);
    }

    public C901560ZIh(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this.LIZ = tabType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C901560ZIh)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C901560ZIh) obj).LIZ}, new Object[]{this.LIZ});
    }
}
