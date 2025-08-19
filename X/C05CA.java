package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05CA, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05CA {
    public final boolean LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C05CA)) {
            return false;
        }
        C05CA c05ca = (C05CA) obj;
        return this.LIZ == c05ca.LIZ && Intrinsics.areEqual(this.LIZIZ, c05ca.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniPreviewActionBarStates(showBackBtn=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C05CA(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
