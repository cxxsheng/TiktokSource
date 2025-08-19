package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kc6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525270Kc6 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<String> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C525270Kc6) {
            return CheckNpe.checkEqual(((C525270Kc6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FileDownloader$Downloader$Params:%s,%s,%s,%s", LIZ());
    }

    public C525270Kc6(String originMD5, String secretKey, String format, List<String> url) {
        Intrinsics.checkNotNullParameter(originMD5, "originMD5");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = originMD5;
        this.LIZIZ = secretKey;
        this.LIZJ = format;
        this.LIZLLL = url;
    }
}
