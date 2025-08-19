package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UvC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791910UvC {
    public final Set<String> LIZ;
    public final Set<String> LIZIZ;
    public final Set<String> LIZJ;

    public C791910UvC() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C791910UvC)) {
            return false;
        }
        C791910UvC c791910UvC = (C791910UvC) obj;
        return Intrinsics.areEqual(this.LIZ, c791910UvC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c791910UvC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c791910UvC.LIZJ);
    }

    public final int hashCode() {
        return (((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create ");
        sb.append(this.LIZ);
        sb.append(", bound ");
        sb.append(this.LIZIZ);
        sb.append(", display");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C791910UvC(int i) {
        this(SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.emptySet());
    }

    public C791910UvC(Set<String> createdComponentIds, Set<String> boundComponentIds, Set<String> displayedComponentIds) {
        Intrinsics.checkNotNullParameter(createdComponentIds, "createdComponentIds");
        Intrinsics.checkNotNullParameter(boundComponentIds, "boundComponentIds");
        Intrinsics.checkNotNullParameter(displayedComponentIds, "displayedComponentIds");
        this.LIZ = createdComponentIds;
        this.LIZIZ = boundComponentIds;
        this.LIZJ = displayedComponentIds;
    }

    public static C791910UvC LIZ(C791910UvC c791910UvC, Set createdComponentIds, Set boundComponentIds, Set displayedComponentIds, int i) {
        if ((i & 1) != 0) {
            createdComponentIds = c791910UvC.LIZ;
        }
        if ((i & 2) != 0) {
            boundComponentIds = c791910UvC.LIZIZ;
        }
        if ((i & 4) != 0) {
            displayedComponentIds = c791910UvC.LIZJ;
        }
        c791910UvC.getClass();
        Intrinsics.checkNotNullParameter(createdComponentIds, "createdComponentIds");
        Intrinsics.checkNotNullParameter(boundComponentIds, "boundComponentIds");
        Intrinsics.checkNotNullParameter(displayedComponentIds, "displayedComponentIds");
        return new C791910UvC(createdComponentIds, boundComponentIds, displayedComponentIds);
    }
}
