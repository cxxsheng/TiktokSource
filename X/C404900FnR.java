package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FnR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404900FnR {
    public final int LIZ;
    public final List<Object> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C404900FnR) {
            return CheckNpe.checkEqual(((C404900FnR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorLinkTabExtViewBinder$SubTabBinderData:%s,%s", LIZ());
    }

    public C404900FnR(int i, List<? extends Object> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZ = i;
        this.LIZIZ = items;
    }
}
