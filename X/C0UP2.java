package X;

import android.content.Context;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UP2, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UP2 {
    public final Context LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LPPLayoutParams:%s", this.LIZ);
    }

    public C0UP2(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UP2)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0UP2) obj).LIZ}, new Object[]{this.LIZ});
    }
}
