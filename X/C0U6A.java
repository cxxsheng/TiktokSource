package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U6A, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U6A {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0U6A) {
            return CheckNpe.checkEqual(((C0U6A) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobTemplateInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C0U6A(String templateIds, String templateTypes, String templateNames, String recommendType, String isKoutuTemplate) {
        Intrinsics.checkNotNullParameter(templateIds, "templateIds");
        Intrinsics.checkNotNullParameter(templateTypes, "templateTypes");
        Intrinsics.checkNotNullParameter(templateNames, "templateNames");
        Intrinsics.checkNotNullParameter(recommendType, "recommendType");
        Intrinsics.checkNotNullParameter(isKoutuTemplate, "isKoutuTemplate");
        this.LIZ = templateIds;
        this.LIZIZ = templateTypes;
        this.LIZJ = templateNames;
        this.LIZLLL = recommendType;
        this.LJ = isKoutuTemplate;
    }
}
