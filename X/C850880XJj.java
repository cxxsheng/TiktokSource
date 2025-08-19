package X;

import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850880XJj {
    public final int LIZ;
    public final Integer LIZIZ;
    public final RectF LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C850880XJj)) {
            return false;
        }
        C850880XJj c850880XJj = (C850880XJj) obj;
        return this.LIZ == c850880XJj.LIZ && Intrinsics.areEqual(this.LIZIZ, c850880XJj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c850880XJj.LIZJ);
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

    public C850880XJj(int i, Integer num, RectF rectF) {
        this.LIZ = i;
        this.LIZIZ = num;
        this.LIZJ = rectF;
    }
}
