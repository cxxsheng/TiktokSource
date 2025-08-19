package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qcd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C678480Qcd {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C678480Qcd) && Intrinsics.areEqual(this.LIZ, ((C678480Qcd) obj).LIZ);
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
        sb.append("InputUIData(hintText=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C678480Qcd() {
        this(null);
    }

    public C678480Qcd(String str) {
        this.LIZ = str;
    }
}
