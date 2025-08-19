package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lnQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375770lnQ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final Map<String, Object> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1375770lnQ) {
            return CheckNpe.checkEqual(((C1375770lnQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SplitRequestParams:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1375770lnQ(String str, String str2, String str3) {
        this(str, str2, new HashMap(), str3, true);
    }

    public C1375770lnQ(String creationId, String uuid, Map perfInfo, String sourceFilePath, boolean z) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(sourceFilePath, "sourceFilePath");
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        this.LIZ = creationId;
        this.LIZIZ = uuid;
        this.LIZJ = sourceFilePath;
        this.LIZLLL = z;
        this.LJ = perfInfo;
    }
}
