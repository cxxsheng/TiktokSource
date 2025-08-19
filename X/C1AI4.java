package X;

import com.ss.android.ugc.aweme.homepage.tabclean.MPFFragmentRecyclePitayaComponent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AI4, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AI4 {
    public MPFFragmentRecyclePitayaComponent.CurrentTabStatus LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MPFFragmentRecyclePitayaComponent$TabVisitedRecord:%s", this.LIZ);
    }

    public C1AI4(MPFFragmentRecyclePitayaComponent.CurrentTabStatus currentTabStatus) {
        Intrinsics.checkNotNullParameter(currentTabStatus, "currentTabStatus");
        this.LIZ = currentTabStatus;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1AI4)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1AI4) obj).LIZ}, new Object[]{this.LIZ});
    }
}
