package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470520IQl {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabGuideResponseFromByteSyncEvent:%s", this.LIZ);
    }

    public C470520IQl(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C470520IQl)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C470520IQl) obj).LIZ}, new Object[]{this.LIZ});
    }
}
