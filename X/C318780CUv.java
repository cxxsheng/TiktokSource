package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318780CUv {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C318780CUv) && Intrinsics.areEqual(this.LIZ, ((C318780CUv) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TryDiagnosisPanelShowEvent(awemeId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318780CUv(String str) {
        this.LIZ = str;
    }
}
