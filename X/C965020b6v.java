package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965020b6v extends AbstractC965010b6u {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SegmentItem$Icon:%s", this.LIZ);
    }

    public C965020b6v(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965020b6v)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C965020b6v) obj).LIZ}, new Object[]{this.LIZ});
    }
}
