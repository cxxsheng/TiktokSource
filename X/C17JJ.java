package X;

import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17JJ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17JJ {
    public final AnchorLinkUser LIZ;
    public final LinkerLeaveContent LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17JJ)) {
            return false;
        }
        C17JJ c17jj = (C17JJ) obj;
        return Intrinsics.areEqual(this.LIZ, c17jj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c17jj.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        LinkerLeaveContent linkerLeaveContent = this.LIZIZ;
        return iHashCode + (linkerLeaveContent == null ? 0 : linkerLeaveContent.hashCode());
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

    public C17JJ(AnchorLinkUser leaveAnchor, LinkerLeaveContent linkerLeaveContent) {
        Intrinsics.checkNotNullParameter(leaveAnchor, "leaveAnchor");
        this.LIZ = leaveAnchor;
        this.LIZIZ = linkerLeaveContent;
    }
}
