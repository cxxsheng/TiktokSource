package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m30, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385430m30 {
    public final UIEvent<C1385410m2y> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1385430m30) && Intrinsics.areEqual(this.LIZ, ((C1385430m30) obj).LIZ);
    }

    public final int hashCode() {
        UIEvent<C1385410m2y> uIEvent = this.LIZ;
        if (uIEvent == null) {
            return 0;
        }
        return uIEvent.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniRedPacketStates(redPacketInitData=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1385430m30() {
        this(null);
    }

    public C1385430m30(UIEvent<C1385410m2y> uIEvent) {
        this.LIZ = uIEvent;
    }
}
