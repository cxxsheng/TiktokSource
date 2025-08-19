package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rgw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C706630Rgw {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECommerceCompileDoneEvent:%s", this.LIZ);
    }

    public C706630Rgw(String videoPath) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        this.LIZ = videoPath;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C706630Rgw)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C706630Rgw) obj).LIZ}, new Object[]{this.LIZ});
    }
}
