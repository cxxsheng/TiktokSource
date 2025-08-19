package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uc4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780050Uc4 {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C780050Uc4) {
            return CheckNpe.checkEqual(((C780050Uc4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonDownloadItem:%s,%s,%s", LIZ());
    }

    public C780050Uc4(int i, String uri, String url) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = i;
        this.LIZIZ = uri;
        this.LIZJ = url;
    }
}
