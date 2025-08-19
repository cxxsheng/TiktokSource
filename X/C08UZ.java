package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.08UZ, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08UZ extends AbstractC2166508Ua {
    public final String LIZ = "send_icon";

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublishBtnEvent$TryPublishCommentEvent:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C08UZ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C08UZ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
