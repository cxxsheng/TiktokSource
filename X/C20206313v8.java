package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13v8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20206313v8 implements C039G {
    public final Boolean LIZ;
    public final Boolean LIZIZ;
    public final C1690660tzJ LIZJ;

    public C20206313v8() {
        this(null, null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20206313v8)) {
            return false;
        }
        C20206313v8 c20206313v8 = (C20206313v8) obj;
        return Intrinsics.areEqual(this.LIZ, c20206313v8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20206313v8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20206313v8.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        C1690660tzJ c1690660tzJ = this.LIZJ;
        return iHashCode2 + (c1690660tzJ != null ? c1690660tzJ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowPageStatePayload(userVisibleHint=");
        sb.append(this.LIZ);
        sb.append(", isTriggeredByNav=");
        sb.append(this.LIZIZ);
        sb.append(", feedLifecycleParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20206313v8(Boolean bool, Boolean bool2, C1690660tzJ c1690660tzJ, int i) {
        bool = (i & 1) != 0 ? null : bool;
        bool2 = (i & 2) != 0 ? null : bool2;
        c1690660tzJ = (i & 4) != 0 ? null : c1690660tzJ;
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = c1690660tzJ;
    }
}
