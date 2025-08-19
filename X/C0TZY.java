package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TZY, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TZY {
    public final CreationData LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0TZY) {
            return CheckNpe.checkEqual(((C0TZY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConcurrentUploadStrategyPool$Config:%s,%s,%s,%s", LIZ());
    }

    public C0TZY(CreationData creationData, int i, boolean z, String publishId) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        this.LIZ = creationData;
        this.LIZIZ = publishId;
        this.LIZJ = z;
        this.LIZLLL = i;
    }
}
