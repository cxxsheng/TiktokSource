package X;

import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MCA, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MCA {
    public final CollectionType LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChangeCollectSubTabEvent:%s", this.LIZ);
    }

    public C0MCA(CollectionType tarSubTab) {
        Intrinsics.checkNotNullParameter(tarSubTab, "tarSubTab");
        this.LIZ = tarSubTab;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MCA)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0MCA) obj).LIZ}, new Object[]{this.LIZ});
    }
}
