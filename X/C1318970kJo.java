package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kJo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318970kJo extends AbstractC1318990kJq {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1318970kJo) && Intrinsics.areEqual(this.LIZ, ((C1318970kJo) obj).LIZ);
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
        sb.append("Prepare(key=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1318970kJo(String str) {
        this.LIZ = str;
    }
}
