package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rGB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585800rGB {
    public final String LIZ = "im_common_highlight";
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final Map<String, String> LJ;
    public final User LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1585800rGB)) {
            return false;
        }
        C1585800rGB c1585800rGB = (C1585800rGB) obj;
        return Intrinsics.areEqual(this.LIZ, c1585800rGB.LIZ) && this.LIZIZ == c1585800rGB.LIZIZ && this.LIZJ == c1585800rGB.LIZJ && this.LIZLLL == c1585800rGB.LIZLLL && Intrinsics.areEqual(this.LJ, c1585800rGB.LJ) && Intrinsics.areEqual(this.LJFF, c1585800rGB.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZLLL;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        Map<String, String> map = this.LJ;
        int iHashCode2 = (i3 + (map == null ? 0 : map.hashCode())) * 31;
        User user = this.LJFF;
        return iHashCode2 + (user != null ? user.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImPinContent(scene=");
        sb.append(this.LIZ);
        sb.append(", msgId=");
        sb.append(this.LIZIZ);
        sb.append(", commenterId=");
        sb.append(this.LIZJ);
        sb.append(", showArea=");
        sb.append(this.LIZLLL);
        sb.append(", buriedPoint=");
        sb.append(this.LJ);
        sb.append(", user=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1585800rGB(long j, long j2, long j3, Map map, User user) {
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = map;
        this.LJFF = user;
    }
}
