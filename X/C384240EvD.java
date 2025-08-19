package X;

import com.bytedance.kmp.live.bean.live_tab.skylight.LiveTabTabData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EvD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384240EvD {
    public final int LIZ;
    public final boolean LIZIZ;
    public final LiveTabTabData[] LIZJ;
    public final C384230EvC LIZLLL;
    public final C384370EvQ LJ;

    public C384240EvD() {
        this(false, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C384240EvD)) {
            return false;
        }
        C384240EvD c384240EvD = (C384240EvD) obj;
        return this.LIZ == c384240EvD.LIZ && this.LIZIZ == c384240EvD.LIZIZ && Intrinsics.areEqual(this.LIZJ, c384240EvD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c384240EvD.LIZLLL) && Intrinsics.areEqual(this.LJ, c384240EvD.LJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        LiveTabTabData[] liveTabTabDataArr = this.LIZJ;
        int iHashCode = (i + (liveTabTabDataArr == null ? 0 : Arrays.hashCode(liveTabTabDataArr))) * 31;
        C384230EvC c384230EvC = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c384230EvC == null ? 0 : c384230EvC.hashCode())) * 31;
        C384370EvQ c384370EvQ = this.LJ;
        return iHashCode2 + (c384370EvQ != null ? c384370EvQ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkyLightDataWrapper(watchLayer=");
        sb.append(this.LIZ);
        sb.append(", isDataEmpty=");
        sb.append(this.LIZIZ);
        sb.append(", tabData=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", serverFoldControlInfo=");
        sb.append(this.LIZLLL);
        sb.append(", refreshInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C384240EvD(boolean z, int i) {
        int i2;
        boolean z2 = z;
        if ((i & 1) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        this(i2, (i & 2) != 0 ? false : z2, null, null, null);
    }

    public C384240EvD(int i, boolean z, LiveTabTabData[] liveTabTabDataArr, C384230EvC c384230EvC, C384370EvQ c384370EvQ) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = liveTabTabDataArr;
        this.LIZLLL = c384230EvC;
        this.LJ = c384370EvQ;
    }
}
