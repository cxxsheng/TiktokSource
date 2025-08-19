package X;

import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.ILinkerLeaveContent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16hP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20885616hP {
    public final IAnchorLinkUser LIZ;
    public final ILinkerLeaveContent LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20885616hP)) {
            return false;
        }
        C20885616hP c20885616hP = (C20885616hP) obj;
        return Intrinsics.areEqual(this.LIZ, c20885616hP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20885616hP.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        ILinkerLeaveContent iLinkerLeaveContent = this.LIZIZ;
        return iHashCode + (iLinkerLeaveContent == null ? 0 : iLinkerLeaveContent.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorLeaveEvent(leaveAnchor=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20885616hP(IAnchorLinkUser leaveAnchor, ILinkerLeaveContent iLinkerLeaveContent) {
        Intrinsics.checkNotNullParameter(leaveAnchor, "leaveAnchor");
        this.LIZ = leaveAnchor;
        this.LIZIZ = iLinkerLeaveContent;
    }
}
