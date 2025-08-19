package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ctP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033520ctP {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1033520ctP() {
        String str = null;
        this(str, str, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1033520ctP) {
            return CheckNpe.checkEqual(((C1033520ctP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MusicDiversionBannerViewInfo:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1033520ctP(String str, String str2, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) == 0 ? null : "");
    }

    public C1033520ctP(String guideText, String mainTitle, String subTitle) {
        Intrinsics.checkNotNullParameter(guideText, "guideText");
        Intrinsics.checkNotNullParameter(mainTitle, "mainTitle");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        this.LIZ = guideText;
        this.LIZIZ = mainTitle;
        this.LIZJ = subTitle;
    }
}
