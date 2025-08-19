package X;

import com.lynx.tasm.TemplateBundle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gR4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169710gR4 {
    public final TemplateBundle LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1169710gR4) {
            return CheckNpe.checkEqual(((C1169710gR4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplateBundleCache:%s,%s,%s", LIZ());
    }

    public C1169710gR4(TemplateBundle templateBundle, String templatePath, String templateGeckoId) {
        Intrinsics.checkNotNullParameter(templateBundle, "templateBundle");
        Intrinsics.checkNotNullParameter(templatePath, "templatePath");
        Intrinsics.checkNotNullParameter(templateGeckoId, "templateGeckoId");
        this.LIZ = templateBundle;
        this.LIZIZ = templatePath;
        this.LIZJ = templateGeckoId;
    }
}
