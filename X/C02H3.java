package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02H3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02H3 {
    public final List<Long> LIZ;

    public C02H3() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimeRecord:%s", this.LIZ);
    }

    public C02H3(List<Long> timestampList) {
        Intrinsics.checkNotNullParameter(timestampList, "timestampList");
        this.LIZ = timestampList;
    }

    public /* synthetic */ C02H3(int i) {
        this(new ArrayList());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02H3)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C02H3) obj).LIZ}, new Object[]{this.LIZ});
    }
}
