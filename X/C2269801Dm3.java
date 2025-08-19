package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dm3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269801Dm3 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2269801Dm3) {
            return CheckNpe.checkEqual(((C2269801Dm3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HighlightPreviewData:%s,%s,%s", LIZ());
    }

    public C2269801Dm3(String mainTitle, String subTitle, String m3u8Url) {
        Intrinsics.checkNotNullParameter(mainTitle, "mainTitle");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(m3u8Url, "m3u8Url");
        this.LIZ = mainTitle;
        this.LIZIZ = subTitle;
        this.LIZJ = m3u8Url;
    }
}
