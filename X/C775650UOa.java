package X;

import android.content.Context;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UOa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775650UOa {
    public final Context LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatEvent$ReportEvent:%s", this.LIZ);
    }

    public C775650UOa(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C775650UOa)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C775650UOa) obj).LIZ}, new Object[]{this.LIZ});
    }
}
