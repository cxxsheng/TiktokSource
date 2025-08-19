package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zwD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919380zwD {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FinalSchemaInfo:%s", this.LIZ);
    }

    public C1919380zwD(String location) {
        Intrinsics.checkNotNullParameter(location, "location");
        this.LIZ = location;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919380zwD)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1919380zwD) obj).LIZ}, new Object[]{this.LIZ});
    }
}
