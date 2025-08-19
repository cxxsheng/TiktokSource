package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lfj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C553000Lfj {
    public final boolean LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C553000Lfj)) {
            return false;
        }
        C553000Lfj c553000Lfj = (C553000Lfj) obj;
        return this.LIZ == c553000Lfj.LIZ && Intrinsics.areEqual(this.LIZIZ, c553000Lfj.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WallpaperUpdateResult(isSuccess=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C553000Lfj() {
        this(true, null);
    }

    public C553000Lfj(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
