package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b82, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965710b82 {
    public final Map<Long, Long> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImMediaVideoProgressSetting$ImVideoProgressConfig:%s", this.LIZ);
    }

    public C965710b82(Map<Long, Long> configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        this.LIZ = configMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965710b82)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C965710b82) obj).LIZ}, new Object[]{this.LIZ});
    }
}
