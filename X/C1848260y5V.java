package X;

import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y5V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848260y5V extends AbstractC1848280y5X {
    public final Object LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserActivePrivacyEvent$OpenFriendSelection:%s", this.LIZ);
    }

    public C1848260y5V(EnterRelationParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1848260y5V)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1848260y5V) obj).LIZ}, new Object[]{this.LIZ});
    }
}
