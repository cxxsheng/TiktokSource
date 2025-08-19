package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FAF, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FAF {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1FAF) {
            return CheckNpe.checkEqual(((C1FAF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplateLoader$TemplateLoadState:%s,%s,%s", LIZ());
    }

    public C1FAF(String templateId, String geckoVersion, boolean z) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(geckoVersion, "geckoVersion");
        this.LIZ = templateId;
        this.LIZIZ = geckoVersion;
        this.LIZJ = z;
    }
}
