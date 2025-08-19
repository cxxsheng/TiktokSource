package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FDP, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FDP implements InterfaceC390660FDh {
    public final String LIZ;
    public final List<C383870Euc> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FDP)) {
            return false;
        }
        C0FDP c0fdp = (C0FDP) obj;
        return Intrinsics.areEqual(this.LIZ, c0fdp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0fdp.LIZIZ);
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    @Override // X.InterfaceC390660FDh
    public final String getPageName() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(", subPages: ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C0FDP(String pageName, List<C383870Euc> subPages) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(subPages, "subPages");
        this.LIZ = pageName;
        this.LIZIZ = subPages;
    }
}
