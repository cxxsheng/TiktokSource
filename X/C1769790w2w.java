package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w2w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1769790w2w {
    public final C1769690w2m LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NowCameraResolutionConfig:%s", this.LIZ);
    }

    public C1769790w2w(C1769690w2m defaultConfig) {
        Intrinsics.checkNotNullParameter(defaultConfig, "defaultConfig");
        this.LIZ = defaultConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1769790w2w)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1769790w2w) obj).LIZ}, new Object[]{this.LIZ});
    }
}
