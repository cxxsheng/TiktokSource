package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Ne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19787112Ne {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19787112Ne) {
            return CheckNpe.checkEqual(((C19787112Ne) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyEnterTabEvent:%s,%s", LIZ());
    }

    public C19787112Ne(String fromTab, String currentTab) {
        Intrinsics.checkNotNullParameter(fromTab, "fromTab");
        Intrinsics.checkNotNullParameter(currentTab, "currentTab");
        this.LIZ = fromTab;
        this.LIZIZ = currentTab;
    }
}
