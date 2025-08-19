package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UP0, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UP0 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetText:%s", this.LIZ);
    }

    public C0UP0(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UP0)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0UP0) obj).LIZ}, new Object[]{this.LIZ});
    }
}
