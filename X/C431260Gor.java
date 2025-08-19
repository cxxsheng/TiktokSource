package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gor, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431260Gor {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECommerceIMCompileDoneEvent:%s", this.LIZ);
    }

    public C431260Gor(String videoPath) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        this.LIZ = videoPath;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C431260Gor)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C431260Gor) obj).LIZ}, new Object[]{this.LIZ});
    }
}
