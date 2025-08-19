package X;

import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.TabChangeSource;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0swF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650320swF {
    public final int LIZ;
    public final int LIZIZ;
    public final TabChangeSource LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1650320swF) {
            return CheckNpe.checkEqual(((C1650320swF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabDataModel:%s,%s,%s", LIZ());
    }

    public C1650320swF(int i, int i2, TabChangeSource changeSource) {
        Intrinsics.checkNotNullParameter(changeSource, "changeSource");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = changeSource;
    }
}
