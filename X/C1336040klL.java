package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0klL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336040klL {
    public final List<Long> LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1336040klL) {
            return CheckNpe.checkEqual(((C1336040klL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrendsCollectEnhanceUtils$ParamsTemplatePixel:%s,%s", LIZ());
    }

    public C1336040klL(List templateId) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        this.LIZ = templateId;
        this.LIZIZ = true;
    }
}
