package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ex7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302141Ex7 {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2302141Ex7)) {
            return false;
        }
        C2302141Ex7 c2302141Ex7 = (C2302141Ex7) obj;
        return this.LIZ == c2302141Ex7.LIZ && this.LIZIZ == c2302141Ex7.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2302141Ex7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2302141Ex7.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DanmuEmojiBitmapModel(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", path=");
        sb.append(this.LIZJ);
        sb.append(", displayText=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2302141Ex7(int i, int i2, String path, String str) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = path;
        this.LIZLLL = str;
    }
}
