package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ysP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878580ysP {
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1878580ysP) {
            return CheckNpe.checkEqual(((C1878580ysP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UploadResourceItem:%s,%s,%s", LIZ());
    }

    public C1878580ysP(String toUploadPath, String tosCacheKey) {
        Intrinsics.checkNotNullParameter(toUploadPath, "toUploadPath");
        Intrinsics.checkNotNullParameter(tosCacheKey, "tosCacheKey");
        this.LIZ = toUploadPath;
        this.LIZIZ = tosCacheKey;
        this.LIZJ = "";
    }
}
