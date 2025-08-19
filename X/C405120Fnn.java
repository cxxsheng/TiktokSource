package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fnn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405120Fnn {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplateManagementEvent:%s", this.LIZ);
    }

    public C405120Fnn(String materialId) {
        Intrinsics.checkNotNullParameter(materialId, "materialId");
        this.LIZ = materialId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C405120Fnn)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C405120Fnn) obj).LIZ}, new Object[]{this.LIZ});
    }
}
