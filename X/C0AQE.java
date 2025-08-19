package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQE, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQE {
    public final long LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final IImageModel LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AQE)) {
            return false;
        }
        C0AQE c0aqe = (C0AQE) obj;
        return this.LIZ == c0aqe.LIZ && this.LIZIZ == c0aqe.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0aqe.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0aqe.LIZLLL) && Intrinsics.areEqual(this.LJ, c0aqe.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int iHashCode = (((((i + ((int) ((j2 >>> 32) ^ j2))) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        IImageModel iImageModel = this.LJ;
        return iHashCode + (iImageModel == null ? 0 : iImageModel.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoteItem(count=");
        sb.append(this.LIZ);
        sb.append(", giftId=");
        sb.append(this.LIZIZ);
        sb.append(", giftName=");
        sb.append(this.LIZJ);
        sb.append(", text=");
        sb.append(this.LIZLLL);
        sb.append(", icon=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0AQE(long j, long j2, String giftName, String text, IImageModel iImageModel) {
        Intrinsics.checkNotNullParameter(giftName, "giftName");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = giftName;
        this.LIZLLL = text;
        this.LJ = iImageModel;
    }
}
