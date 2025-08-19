package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969880bEl {
    public final int LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969880bEl)) {
            return false;
        }
        C969880bEl c969880bEl = (C969880bEl) obj;
        return this.LIZ == c969880bEl.LIZ && this.LIZIZ == c969880bEl.LIZIZ && Intrinsics.areEqual(this.LIZJ, c969880bEl.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreatePlaylistError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", isProhibit=");
        sb.append(this.LIZIZ);
        sb.append(", msg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C969880bEl(int i, boolean z, String str) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = str;
    }
}
