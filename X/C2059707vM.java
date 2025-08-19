package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2059707vM {
    public final Map<Integer, C271290AdQ> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DefaultTabDataEvent:%s", this.LIZ);
    }

    public C2059707vM(Map<Integer, C271290AdQ> defaultTabDataMap) {
        Intrinsics.checkNotNullParameter(defaultTabDataMap, "defaultTabDataMap");
        this.LIZ = defaultTabDataMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2059707vM)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2059707vM) obj).LIZ}, new Object[]{this.LIZ});
    }
}
