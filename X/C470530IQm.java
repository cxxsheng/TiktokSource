package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470530IQm {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PanelSwitchTabEvent:%s", this.LIZ);
    }

    public C470530IQm(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C470530IQm)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C470530IQm) obj).LIZ}, new Object[]{this.LIZ});
    }
}
