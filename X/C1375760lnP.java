package X;

import android.util.Size;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lnP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375760lnP {
    public final String LIZ;
    public final Size LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1375760lnP) {
            return CheckNpe.checkEqual(((C1375760lnP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UploadSourceRequestParams:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('_');
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C1375760lnP(String filePath, Size uploadResolution) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(uploadResolution, "uploadResolution");
        this.LIZ = filePath;
        this.LIZIZ = uploadResolution;
    }
}
