package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PPy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648750PPy {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C648750PPy) {
            return CheckNpe.checkEqual(((C648750PPy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LyricsDownloadInfo:%s,%s,%s,%s", LIZ());
    }

    public C648750PPy(int i, long j, String lyricsUrl, String savePath) {
        Intrinsics.checkNotNullParameter(lyricsUrl, "lyricsUrl");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        this.LIZ = lyricsUrl;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = savePath;
    }
}
