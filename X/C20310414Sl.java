package X;

import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Sl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20310414Sl {
    public final IAnchorLinkUserList LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;

    public C20310414Sl() {
        this(null, false, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20310414Sl)) {
            return false;
        }
        C20310414Sl c20310414Sl = (C20310414Sl) obj;
        return Intrinsics.areEqual(this.LIZ, c20310414Sl.LIZ) && this.LIZIZ == c20310414Sl.LIZIZ && this.LIZJ == c20310414Sl.LIZJ;
    }

    public final int hashCode() {
        IAnchorLinkUserList iAnchorLinkUserList = this.LIZ;
        int iHashCode = (iAnchorLinkUserList == null ? 0 : iAnchorLinkUserList.hashCode()) * 31;
        int i = this.LIZIZ ? 1231 : 1237;
        long j = this.LIZJ;
        return ((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadLinkListData(data=");
        sb.append(this.LIZ);
        sb.append(", isRequesting=");
        sb.append(this.LIZIZ);
        sb.append(", timestamp=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20310414Sl(IAnchorLinkUserList iAnchorLinkUserList, boolean z, int i) {
        long jCurrentTimeMillis;
        iAnchorLinkUserList = (i & 1) != 0 ? null : iAnchorLinkUserList;
        z = (i & 2) != 0 ? false : z;
        if ((i & 4) != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        this.LIZ = iAnchorLinkUserList;
        this.LIZIZ = z;
        this.LIZJ = jCurrentTimeMillis;
    }
}
