package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GEk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416430GEk {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCEffectDownloadInput:%s", this.LIZ);
    }

    public C416430GEk(String ugcEffectId) {
        Intrinsics.checkNotNullParameter(ugcEffectId, "ugcEffectId");
        this.LIZ = ugcEffectId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C416430GEk)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C416430GEk) obj).LIZ}, new Object[]{this.LIZ});
    }
}
