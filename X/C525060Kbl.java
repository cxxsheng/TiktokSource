package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kbl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525060Kbl extends AbstractC525080Kbn {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FileMessageSender$Uploader$Status$Failed:%s", this.LIZ);
    }

    public C525060Kbl(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZ = errorMsg;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C525060Kbl)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C525060Kbl) obj).LIZ}, new Object[]{this.LIZ});
    }
}
