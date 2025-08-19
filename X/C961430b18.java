package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b18, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961430b18 {
    public final String LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C961430b18)) {
            return false;
        }
        C961430b18 c961430b18 = (C961430b18) obj;
        return Intrinsics.areEqual(this.LIZ, c961430b18.LIZ) && this.LIZIZ == c961430b18.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DislikeOperationHandleExtra(feedback=");
        sb.append(this.LIZ);
        sb.append(", isFromLynx=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C961430b18(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
