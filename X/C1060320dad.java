package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060320dad {
    public final Boolean LIZ;
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1060320dad)) {
            return false;
        }
        C1060320dad c1060320dad = (C1060320dad) obj;
        return Intrinsics.areEqual(this.LIZ, c1060320dad.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1060320dad.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelHolderAnimParam(visible=");
        sb.append(this.LIZ);
        sb.append(", isReset=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1060320dad(Boolean bool, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
    }
}
