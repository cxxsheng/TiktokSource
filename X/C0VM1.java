package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VM1, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VM1 extends C0VM3 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExpiredInfo$Frontier:%s", this.LIZ);
    }

    public C0VM1(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VM1)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0VM1) obj).LIZ}, new Object[]{this.LIZ});
    }
}
