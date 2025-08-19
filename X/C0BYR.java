package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BYR, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BYR {

    @SerializedName("prompts")
    public final String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PaidQueueSettingsResponse:%s", this.LIZ);
    }

    public C0BYR(String prompts) {
        Intrinsics.checkNotNullParameter(prompts, "prompts");
        this.LIZ = prompts;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0BYR)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0BYR) obj).LIZ}, new Object[]{this.LIZ});
    }
}
