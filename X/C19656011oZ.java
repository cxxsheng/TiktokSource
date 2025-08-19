package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11oZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19656011oZ implements InterfaceC673990QPa {
    public final C19638011lf LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C19656011oZ) && Intrinsics.areEqual(this.LIZ, ((C19656011oZ) obj).LIZ);
    }

    public final int hashCode() {
        C19638011lf c19638011lf = this.LIZ;
        if (c19638011lf == null) {
            return 0;
        }
        return c19638011lf.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColListSelfProps(pageInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19656011oZ() {
        this(null);
    }

    public C19656011oZ(C19638011lf c19638011lf) {
        this.LIZ = c19638011lf;
    }
}
