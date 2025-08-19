package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AtV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281260AtV {
    public final long LIZ;
    public final String LIZIZ;
    public final Pair<Integer, Integer> LIZJ;
    public final int LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C281260AtV)) {
            return false;
        }
        C281260AtV c281260AtV = (C281260AtV) obj;
        return this.LIZ == c281260AtV.LIZ && Intrinsics.areEqual(this.LIZIZ, c281260AtV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c281260AtV.LIZJ) && this.LIZLLL == c281260AtV.LIZLLL && this.LJ == c281260AtV.LJ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        return ((((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomInfo(roomId=");
        sb.append(this.LIZ);
        sb.append(", anchorId=");
        sb.append(this.LIZIZ);
        sb.append(", videoSize=");
        sb.append(this.LIZJ);
        sb.append(", screenOrientation=");
        sb.append(this.LIZLLL);
        sb.append(", enableSwitch=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C281260AtV(long j, String str, Pair<Integer, Integer> videoSize, int i, boolean z) {
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = videoSize;
        this.LIZLLL = i;
        this.LJ = z;
    }
}
