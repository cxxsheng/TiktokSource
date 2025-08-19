package X;

import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oJ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1472240oJ1 {
    public final ShelfCardInfo LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1472240oJ1) {
            return CheckNpe.checkEqual(((C1472240oJ1) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShelfManagementCardInfo:%s,%s", LIZIZ());
    }

    public C1472240oJ1(ShelfCardInfo shelfCardInfo, boolean z) {
        Intrinsics.checkNotNullParameter(shelfCardInfo, "shelfCardInfo");
        this.LIZ = shelfCardInfo;
        this.LIZIZ = z;
    }

    public static C1472240oJ1 LIZ(C1472240oJ1 c1472240oJ1, boolean z) {
        ShelfCardInfo shelfCardInfo = c1472240oJ1.LIZ;
        c1472240oJ1.getClass();
        Intrinsics.checkNotNullParameter(shelfCardInfo, "shelfCardInfo");
        return new C1472240oJ1(shelfCardInfo, z);
    }
}
