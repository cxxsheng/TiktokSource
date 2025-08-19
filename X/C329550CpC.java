package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CpC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329550CpC {
    public final int LIZ;
    public final Bitmap LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C329550CpC)) {
            return false;
        }
        C329550CpC c329550CpC = (C329550CpC) obj;
        return this.LIZ == c329550CpC.LIZ && Intrinsics.areEqual(this.LIZIZ, c329550CpC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c329550CpC.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SequenceBitmap(index=");
        sb.append(this.LIZ);
        sb.append(", bitmap=");
        sb.append(this.LIZIZ);
        sb.append(", url=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C329550CpC(int i, String str, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.LIZ = i;
        this.LIZIZ = bitmap;
        this.LIZJ = str;
    }
}
