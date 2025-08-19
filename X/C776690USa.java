package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0USa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776690USa {
    public final boolean LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final Map<String, String> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776690USa) {
            return CheckNpe.checkEqual(((C776690USa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CutSameGamePlayEffectHelper$GamePlayProcessResult:%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C776690USa(boolean z, String str, Map map, int i) {
        this(z, (i & 2) != 0 ? "" : str, 0, (Map<String, String>) map);
    }

    public C776690USa(boolean z, String errorMsg, int i, Map<String, String> processResultData) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(processResultData, "processResultData");
        this.LIZ = z;
        this.LIZIZ = errorMsg;
        this.LIZJ = i;
        this.LIZLLL = processResultData;
    }
}
