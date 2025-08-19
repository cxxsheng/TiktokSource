package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318930CVk {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C318930CVk) && Intrinsics.areEqual(this.LIZ, ((C318930CVk) obj).LIZ);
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
        sb.append("VideoCoverChangedEvent(coverPath=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318930CVk(String str) {
        this.LIZ = str;
    }
}
