package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.182Z, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C182Z {
    public final String LIZ;
    public boolean LIZIZ;

    public /* synthetic */ C182Z() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C182Z) {
            return CheckNpe.checkEqual(((C182Z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnnouncementWeekdayInfo:%s,%s", LIZ());
    }

    public C182Z(String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = z;
    }
}
