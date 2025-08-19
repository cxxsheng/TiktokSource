package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1772130w6i extends AbstractC1772140w6j {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1772130w6i) && Intrinsics.areEqual(this.LIZ, ((C1772130w6i) obj).LIZ);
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
        sb.append("Saved(path=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1772130w6i(String str) {
        this.LIZ = str;
    }
}
