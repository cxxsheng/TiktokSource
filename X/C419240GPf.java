package X;

import com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419240GPf {
    public final MultiLoraTemplateItem LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoraDuetItem:%s", this.LIZ);
    }

    public C419240GPf(MultiLoraTemplateItem model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C419240GPf)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C419240GPf) obj).LIZ}, new Object[]{this.LIZ});
    }
}
