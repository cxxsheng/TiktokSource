package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nCV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429760nCV {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenPopupGiftDialogEvent:%s", this.LIZ);
    }

    public C1429760nCV(String clickSource) {
        Intrinsics.checkNotNullParameter(clickSource, "clickSource");
        this.LIZ = clickSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1429760nCV)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1429760nCV) obj).LIZ}, new Object[]{this.LIZ});
    }
}
