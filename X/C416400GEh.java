package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GEh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416400GEh {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCStaticCoverDownloadInput:%s", this.LIZ);
    }

    public C416400GEh(String staticCover) {
        Intrinsics.checkNotNullParameter(staticCover, "staticCover");
        this.LIZ = staticCover;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C416400GEh)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C416400GEh) obj).LIZ}, new Object[]{this.LIZ});
    }
}
