package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vlj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759120vlj implements InterfaceC19626311jm {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Boolean LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1759120vlj) && Intrinsics.areEqual(this.LIZ, ((C1759120vlj) obj).LIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractionPlayEntranceState(layerVisible=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1759120vlj() {
        this(Boolean.TRUE);
    }

    public C1759120vlj(Boolean bool) {
        this.LIZ = bool;
    }
}
