package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PgV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C655400PgV {
    public final String LIZ;

    public C655400PgV() {
        this("recommend");
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("QuickBackToTopEvent:%s", this.LIZ);
    }

    public C655400PgV(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LIZ = tabName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C655400PgV)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C655400PgV) obj).LIZ}, new Object[]{this.LIZ});
    }
}
