package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GEj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416420GEj {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCDownloadEffectInput:%s", this.LIZ);
    }

    public C416420GEj(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        this.LIZ = effectId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C416420GEj)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C416420GEj) obj).LIZ}, new Object[]{this.LIZ});
    }
}
