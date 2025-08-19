package X;

import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gcc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423670Gcc extends AbstractC423750Gck {
    public final AiProfileModelResponse LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AITemplateItem$AIPortraitLoraItem:%s", this.LIZ);
    }

    public C423670Gcc(AiProfileModelResponse model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C423670Gcc)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C423670Gcc) obj).LIZ}, new Object[]{this.LIZ});
    }
}
