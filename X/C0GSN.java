package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GSN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GSN {
    public final AiPortraitModelStruct LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PortraitSwitchItem:%s", this.LIZ);
    }

    public C0GSN(AiPortraitModelStruct model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GSN)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0GSN) obj).LIZ}, new Object[]{this.LIZ});
    }
}
