package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVC, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CVC {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0CVC) && Intrinsics.areEqual(this.LIZ, ((C0CVC) obj).LIZ);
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
        sb.append("EnterShootPageEvent(newSelectedMethod=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CVC() {
        this(null);
    }

    public C0CVC(String str) {
        this.LIZ = str;
    }
}
