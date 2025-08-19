package X;

import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0CbG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320910CbG {
    public final List<IAction> LIZ;

    static {
        new Object() { // from class: X.0CQU
        };
    }

    public C320910CbG() {
        this(null);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GroupActionParams:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C320910CbG(List<? extends IAction> list) {
        this.LIZ = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320910CbG)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C320910CbG) obj).LIZ}, new Object[]{this.LIZ});
    }
}
