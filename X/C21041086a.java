package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.086a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21041086a {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RefreshFormatAiExtEvent:%s", this.LIZ);
    }

    public C21041086a(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = from;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21041086a)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C21041086a) obj).LIZ}, new Object[]{this.LIZ});
    }
}
