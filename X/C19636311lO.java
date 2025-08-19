package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11lO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19636311lO implements InterfaceC19626311jm {
    public static final /* synthetic */ int LIZJ = 0;
    public final Boolean LIZ;
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19636311lO)) {
            return false;
        }
        C19636311lO c19636311lO = (C19636311lO) obj;
        return Intrinsics.areEqual(this.LIZ, c19636311lO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19636311lO.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomLoadingState(isLoading=");
        sb.append(this.LIZ);
        sb.append(", isLoadError=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19636311lO() {
        this(null, null);
    }

    public C19636311lO(Boolean bool, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
    }
}
