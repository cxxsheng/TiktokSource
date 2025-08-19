package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.settings.RequestTagAutoCallersSettings;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UQ0, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UQ0 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("callers")
    public final List<String> LIZIZ;

    public C0UQ0() {
        this(false, null, 3, null);
    }

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UQ0) {
            return CheckNpe.checkEqual(((C0UQ0) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RequestTagAutoCallersConfig:%s,%s", LIZJ());
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C0UQ0(boolean z, List<String> callers) {
        Intrinsics.checkNotNullParameter(callers, "callers");
        this.LIZ = z;
        this.LIZIZ = callers;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0UQ0(boolean z, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        z = (i & 1) != 0 ? true : z;
        if ((i & 2) != 0) {
            List<String> list2 = RequestTagAutoCallersSettings.LIZ;
            list = RequestTagAutoCallersSettings.LIZ;
        }
        this(z, list);
    }
}
