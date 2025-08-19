package X;

import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06zS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1830306zS {
    public final int LIZ;
    public final Drawable LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1830306zS)) {
            return false;
        }
        C1830306zS c1830306zS = (C1830306zS) obj;
        return this.LIZ == c1830306zS.LIZ && Intrinsics.areEqual(this.LIZIZ, c1830306zS.LIZIZ) && this.LIZJ == c1830306zS.LIZJ && this.LIZLLL == c1830306zS.LIZLLL;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Drawable drawable = this.LIZIZ;
        int iHashCode = (((i + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.LIZJ) * 31;
        long j = this.LIZLLL;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThumbDrawableInfo(status=");
        sb.append(this.LIZ);
        sb.append(", drawable=");
        sb.append(this.LIZIZ);
        sb.append(", thumbIndex=");
        sb.append(this.LIZJ);
        sb.append(", startLoadTimeStamp=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1830306zS(int i, int i2, long j, RoundedBitmapDrawable roundedBitmapDrawable) {
        this.LIZ = i;
        this.LIZIZ = roundedBitmapDrawable;
        this.LIZJ = i2;
        this.LIZLLL = j;
    }
}
