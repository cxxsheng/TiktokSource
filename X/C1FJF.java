package X;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieTask;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FJF, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FJF {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public LottieTask<LottieComposition> LIZLLL;
    public final long LJ;

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        LottieTask<LottieComposition> lottieTask = this.LIZLLL;
        int iHashCode2 = lottieTask == null ? 0 : lottieTask.hashCode();
        long j = this.LJ;
        return ((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeLottieTask(lottieUrl=");
        sb.append(this.LIZ);
        sb.append(", isDarkMode=");
        sb.append(this.LIZIZ);
        sb.append(", isSelected=");
        sb.append(this.LIZJ);
        sb.append(", task=");
        sb.append(this.LIZLLL);
        sb.append(", startTime=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C1FJF)) {
            return false;
        }
        C1FJF c1fjf = (C1FJF) obj;
        if (!Intrinsics.areEqual(this.LIZ, c1fjf.LIZ) || this.LIZIZ != c1fjf.LIZIZ || this.LIZJ != c1fjf.LIZJ) {
            return false;
        }
        return true;
    }

    public C1FJF(String lottieUrl, boolean z, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(lottieUrl, "lottieUrl");
        this.LIZ = lottieUrl;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = null;
        this.LJ = j;
    }
}
