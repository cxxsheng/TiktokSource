package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NH5, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NH5 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0NH5) {
            return CheckNpe.checkEqual(((C0NH5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECMallBackViewConfig:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0NH5(String content, String targetSchema, String targetSchemaParams, String previousPage, String enableReturnByStep, String landingTabId) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(targetSchema, "targetSchema");
        Intrinsics.checkNotNullParameter(targetSchemaParams, "targetSchemaParams");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(enableReturnByStep, "enableReturnByStep");
        Intrinsics.checkNotNullParameter(landingTabId, "landingTabId");
        this.LIZ = content;
        this.LIZIZ = targetSchema;
        this.LIZJ = targetSchemaParams;
        this.LIZLLL = true;
        this.LJ = 0;
        this.LJFF = previousPage;
        this.LJI = enableReturnByStep;
        this.LJII = landingTabId;
    }
}
