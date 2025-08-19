package X;

import com.lynx.tasm.TemplateBundle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YtM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C892690YtM {
    public final TemplateBundle LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EcomSearchLynxTemplateDecodeHelper$TemplateBundleCache:%s", this.LIZ);
    }

    public C892690YtM(TemplateBundle templateBundle) {
        Intrinsics.checkNotNullParameter(templateBundle, "templateBundle");
        this.LIZ = templateBundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C892690YtM)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C892690YtM) obj).LIZ}, new Object[]{this.LIZ});
    }
}
