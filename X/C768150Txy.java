package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Txy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768150Txy {
    public final String LIZ;
    public final String LIZIZ;
    public final HashMap<String, Object> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C768150Txy) {
            return CheckNpe.checkEqual(((C768150Txy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIEnhanceDataInput:%s,%s,%s", LIZ());
    }

    public C768150Txy(String creationId, String filePath, HashMap<String, Object> perfInfo) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        this.LIZ = creationId;
        this.LIZIZ = filePath;
        this.LIZJ = perfInfo;
    }
}
