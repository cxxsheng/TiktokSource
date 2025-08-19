package X;

import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C6r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C312500C6r {
    public final ILinkPlayerInfoBridge LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C312500C6r)) {
            return false;
        }
        C312500C6r c312500C6r = (C312500C6r) obj;
        return Intrinsics.areEqual(this.LIZ, c312500C6r.LIZ) && this.LIZIZ == c312500C6r.LIZIZ;
    }

    public final int hashCode() {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.LIZ;
        return ((iLinkPlayerInfoBridge == null ? 0 : iLinkPlayerInfoBridge.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelfDisciplineEndEvent(leavingUser=");
        sb.append(this.LIZ);
        sb.append(", isLeaving=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C312500C6r(ILinkPlayerInfoBridge iLinkPlayerInfoBridge, boolean z) {
        this.LIZ = iLinkPlayerInfoBridge;
        this.LIZIZ = z;
    }
}
