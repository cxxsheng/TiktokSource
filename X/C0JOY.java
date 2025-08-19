package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JOY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JOY {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0JOY) {
            return CheckNpe.checkEqual(((C0JOY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SensitiveServiceImpl$FileToDownload:%s,%s", LIZ());
    }

    public C0JOY(String downLoadUrl, String fileName) {
        Intrinsics.checkNotNullParameter(downLoadUrl, "downLoadUrl");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.LIZ = downLoadUrl;
        this.LIZIZ = fileName;
    }
}
