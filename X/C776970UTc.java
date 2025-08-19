package X;

import com.bytedance.android.live.revlink.link.core.layoutstatus.MainBackupStreamStatus;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776970UTc {
    public final String LIZ;
    public final IAnchorLinkUser LIZIZ;
    public final MainBackupStreamStatus LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C776970UTc)) {
            return false;
        }
        C776970UTc c776970UTc = (C776970UTc) obj;
        return Intrinsics.areEqual(this.LIZ, c776970UTc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c776970UTc.LIZIZ) && this.LIZJ == c776970UTc.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        IAnchorLinkUser iAnchorLinkUser = this.LIZIZ;
        return ((iHashCode + (iAnchorLinkUser != null ? iAnchorLinkUser.hashCode() : 0)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MainBackupStreamHandle(interactId=");
        sb.append(this.LIZ);
        sb.append(", linkUser=");
        sb.append(this.LIZIZ);
        sb.append(", status=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C776970UTc(String str, IAnchorLinkUser iAnchorLinkUser, MainBackupStreamStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = str;
        this.LIZIZ = iAnchorLinkUser;
        this.LIZJ = status;
    }
}
