package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UXw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778210UXw {
    public final Pair<C0XP2, C0XP2> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfileSideBarHotSwitchEvent:%s", this.LIZ);
    }

    public C778210UXw(Pair<C0XP2, C0XP2> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778210UXw)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C778210UXw) obj).LIZ}, new Object[]{this.LIZ});
    }
}
