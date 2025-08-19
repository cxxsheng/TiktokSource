package X;

import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s0v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614780s0v {
    public final String LIZ;
    public final long LIZIZ;
    public final BannerInRoomCollection LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1614780s0v)) {
            return false;
        }
        C1614780s0v c1614780s0v = (C1614780s0v) obj;
        return Intrinsics.areEqual(this.LIZ, c1614780s0v.LIZ) && this.LIZIZ == c1614780s0v.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1614780s0v.LIZJ) && this.LIZLLL == c1614780s0v.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BannerData(logId=");
        sb.append(this.LIZ);
        sb.append(", roomId=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(", position=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1614780s0v(String str, long j, BannerInRoomCollection data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = data;
        this.LIZLLL = i;
    }
}
