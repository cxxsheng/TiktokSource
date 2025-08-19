package X;

import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XJf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850840XJf {
    public final int LIZ;
    public final Integer LIZIZ;
    public final RectF LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C850840XJf)) {
            return false;
        }
        C850840XJf c850840XJf = (C850840XJf) obj;
        return this.LIZ == c850840XJf.LIZ && Intrinsics.areEqual(this.LIZIZ, c850840XJf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c850840XJf.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Integer num = this.LIZIZ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        RectF rectF = this.LIZJ;
        return iHashCode + (rectF != null ? rectF.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Detection(changingPart=");
        sb.append(this.LIZ);
        sb.append(", detectIndex=");
        sb.append(this.LIZIZ);
        sb.append(", rect=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C850840XJf(int i, Integer num, RectF rectF) {
        this.LIZ = i;
        this.LIZIZ = num;
        this.LIZJ = rectF;
    }
}
