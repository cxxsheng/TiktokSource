package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UWj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777820UWj {
    public final boolean LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777820UWj)) {
            return false;
        }
        C777820UWj c777820UWj = (C777820UWj) obj;
        return this.LIZ == c777820UWj.LIZ && Intrinsics.areEqual(this.LIZIZ, c777820UWj.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlideAwaitResult(slided=");
        sb.append(this.LIZ);
        sb.append(", anim=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C777820UWj(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
