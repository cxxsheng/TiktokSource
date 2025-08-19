package X;

import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Bq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21031117Bq {
    public final RectF LIZ;
    public final boolean LIZIZ;
    public final Integer LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21031117Bq)) {
            return false;
        }
        C21031117Bq c21031117Bq = (C21031117Bq) obj;
        return Intrinsics.areEqual(this.LIZ, c21031117Bq.LIZ) && this.LIZIZ == c21031117Bq.LIZIZ && Intrinsics.areEqual(this.LIZJ, c21031117Bq.LIZJ) && this.LIZLLL == c21031117Bq.LIZLLL;
    }

    public final int hashCode() {
        RectF rectF = this.LIZ;
        int iHashCode = (((rectF == null ? 0 : rectF.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Integer num = this.LIZJ;
        return ((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RevStreamRenderData(contentInScreen=");
        sb.append(this.LIZ);
        sb.append(", needBackGround=");
        sb.append(this.LIZIZ);
        sb.append(", version=");
        sb.append(this.LIZJ);
        sb.append(", isPortrait=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21031117Bq(RectF rectF, boolean z, Integer num, boolean z2) {
        this.LIZ = rectF;
        this.LIZIZ = z;
        this.LIZJ = num;
        this.LIZLLL = z2;
    }
}
