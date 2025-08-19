package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.13BZ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13BZ {
    public final String LIZ = "0";
    public final ArrayDeque<C20010313Ba> LIZIZ = new ArrayDeque<>(7);

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WeeklyPerformance:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13BZ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C13BZ) obj).LIZ}, new Object[]{this.LIZ});
    }

    public final void LIZ(String[] weekPerformanceArray) {
        Intrinsics.checkNotNullParameter(weekPerformanceArray, "weekPerformanceArray");
        for (String str : weekPerformanceArray) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"#"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 5) {
                this.LIZIZ.add(new C20010313Ba((String) listSplit$default.get(0), (String) listSplit$default.get(1), (String) listSplit$default.get(2), (String) listSplit$default.get(3), (String) listSplit$default.get(4)));
            }
        }
    }
}
