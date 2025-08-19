package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dlp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352940Dlp {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Map<String, Object> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C352940Dlp) {
            return CheckNpe.checkEqual(((C352940Dlp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CalCurSkuIdResult:%s,%s,%s,%s,%s", LIZ());
    }

    public C352940Dlp(String nextSkuId, String nextSpecsContent, String nextPicSpecItemId, String nextHeadImg, Map<String, ? extends Object> nextSpecItemsState) {
        Intrinsics.checkNotNullParameter(nextSkuId, "nextSkuId");
        Intrinsics.checkNotNullParameter(nextSpecsContent, "nextSpecsContent");
        Intrinsics.checkNotNullParameter(nextPicSpecItemId, "nextPicSpecItemId");
        Intrinsics.checkNotNullParameter(nextHeadImg, "nextHeadImg");
        Intrinsics.checkNotNullParameter(nextSpecItemsState, "nextSpecItemsState");
        this.LIZ = nextSkuId;
        this.LIZIZ = nextSpecsContent;
        this.LIZJ = nextPicSpecItemId;
        this.LIZLLL = nextHeadImg;
        this.LJ = nextSpecItemsState;
    }
}
