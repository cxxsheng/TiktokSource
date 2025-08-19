package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Co5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328860Co5 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HandleActionParams:%s", this.LIZ);
    }

    public C328860Co5(String actionName) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        this.LIZ = actionName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C328860Co5)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C328860Co5) obj).LIZ}, new Object[]{this.LIZ});
    }
}
