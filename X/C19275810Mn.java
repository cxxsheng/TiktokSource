package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Mn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19275810Mn implements C039G {
    public final Boolean LIZ;
    public final Boolean LIZIZ;

    public C19275810Mn() {
        this((Boolean) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19275810Mn)) {
            return false;
        }
        C19275810Mn c19275810Mn = (C19275810Mn) obj;
        return Intrinsics.areEqual(this.LIZ, c19275810Mn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19275810Mn.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabStatePayload(userVisibleHint=");
        sb.append(this.LIZ);
        sb.append(", prevVisible=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C19275810Mn(Boolean bool, int i) {
        this((i & 1) != 0 ? null : bool, (Boolean) null);
    }

    public C19275810Mn(Boolean bool, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
    }
}
