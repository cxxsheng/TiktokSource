package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LSj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547460LSj extends AbstractC547470LSk {
    public final C815870Vsk LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NotifyNewGuideInfoAction:%s", this.LIZ);
    }

    public C547460LSj(C815870Vsk guideInfo) {
        Intrinsics.checkNotNullParameter(guideInfo, "guideInfo");
        this.LIZ = guideInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C547460LSj)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C547460LSj) obj).LIZ}, new Object[]{this.LIZ});
    }
}
