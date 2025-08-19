package X;

import com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0g6E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156790g6E {
    public final PageLoadReason LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Data:%s", this.LIZ);
    }

    public C1156790g6E(PageLoadReason pageLoadReason) {
        this.LIZ = pageLoadReason;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1156790g6E)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1156790g6E) obj).LIZ}, new Object[]{this.LIZ});
    }
}
