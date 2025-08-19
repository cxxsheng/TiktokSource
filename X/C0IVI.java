package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IVI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IVI {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnniePageInfo:%s", this.LIZ);
    }

    public C0IVI(String lynxSchema) {
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
        this.LIZ = lynxSchema;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0IVI)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0IVI) obj).LIZ}, new Object[]{this.LIZ});
    }
}
