package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N82, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N82 {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0N82) {
            return CheckNpe.checkEqual(((C0N82) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MallCategoryTabDataManager$TabConfig:%s,%s", LIZ());
    }

    public C0N82(String tabConfigStr, Map<String, ? extends Object> tabConfig) {
        Intrinsics.checkNotNullParameter(tabConfigStr, "tabConfigStr");
        Intrinsics.checkNotNullParameter(tabConfig, "tabConfig");
        this.LIZ = tabConfigStr;
        this.LIZIZ = tabConfig;
    }
}
