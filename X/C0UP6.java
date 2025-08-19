package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UP6, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UP6 {

    @SerializedName("model_use_priority")
    public final C0UPA LIZ;

    public final C0UPA LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ClientAiPreOptionRespData:%s", this.LIZ);
    }

    public C0UP6(C0UPA modelUsePriority) {
        Intrinsics.checkNotNullParameter(modelUsePriority, "modelUsePriority");
        this.LIZ = modelUsePriority;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UP6)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0UP6) obj).LIZ}, new Object[]{this.LIZ});
    }
}
