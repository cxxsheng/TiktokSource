package X;

import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05fd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1452605fd {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final XrRoomInfo LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1452605fd)) {
            return false;
        }
        C1452605fd c1452605fd = (C1452605fd) obj;
        return Intrinsics.areEqual(this.LIZ, c1452605fd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1452605fd.LIZIZ) && this.LIZJ == c1452605fd.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1452605fd.LIZLLL) && Intrinsics.areEqual(this.LJ, c1452605fd.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrFeedShareDebugInfo(key=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(", isAidList=");
        sb.append(this.LIZJ);
        sb.append(", mixMsgType=");
        sb.append(this.LIZLLL);
        sb.append(", roomInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1452605fd(String key, String value, boolean z, String str, XrRoomInfo roomInfo, int i) {
        z = (i & 4) != 0 ? false : z;
        str = (i & 8) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        this.LIZ = key;
        this.LIZIZ = value;
        this.LIZJ = z;
        this.LIZLLL = str;
        this.LJ = roomInfo;
    }
}
