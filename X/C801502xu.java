package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02xu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C801502xu {
    public final Map<String, String> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MusicCommonEventData:%s", this.LIZ);
    }

    public C801502xu(Map<String, String> commonEventData) {
        Intrinsics.checkNotNullParameter(commonEventData, "commonEventData");
        this.LIZ = commonEventData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C801502xu)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C801502xu) obj).LIZ}, new Object[]{this.LIZ});
    }
}
