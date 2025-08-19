package X;

import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CJ0, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CJ0 {
    public final SeiAppData LIZ;
    public final SeiAppData LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CJ0)) {
            return false;
        }
        C0CJ0 c0cj0 = (C0CJ0) obj;
        return Intrinsics.areEqual(this.LIZ, c0cj0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cj0.LIZIZ) && this.LIZJ == c0cj0.LIZJ && this.LIZLLL == c0cj0.LIZLLL;
    }

    public final int hashCode() {
        SeiAppData seiAppData = this.LIZ;
        return ((((((seiAppData == null ? 0 : seiAppData.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeiDataCompareResult(oldData=");
        sb.append(this.LIZ);
        sb.append(", newData=");
        sb.append(this.LIZIZ);
        sb.append(", coreDataChanged=");
        sb.append(this.LIZJ);
        sb.append(", talkingDataChanged=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CJ0(SeiAppData seiAppData, SeiAppData newData, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        this.LIZ = seiAppData;
        this.LIZIZ = newData;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
