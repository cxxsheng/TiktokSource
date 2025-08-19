package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18FL, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18FL {
    public final boolean LIZ;
    public final Boolean LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18FL)) {
            return false;
        }
        C18FL c18fl = (C18FL) obj;
        return this.LIZ == c18fl.LIZ && Intrinsics.areEqual(this.LIZIZ, c18fl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c18fl.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode = (i + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadingState(isLoading=");
        sb.append(this.LIZ);
        sb.append(", result=");
        sb.append(this.LIZIZ);
        sb.append(", toastMsg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C18FL(boolean z, Boolean bool, int i) {
        this(z, (i & 2) != 0 ? null : bool, (String) null);
    }

    public C18FL(boolean z, Boolean bool, String str) {
        this.LIZ = z;
        this.LIZIZ = bool;
        this.LIZJ = str;
    }
}
