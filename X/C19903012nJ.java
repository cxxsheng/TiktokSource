package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.tracker.PlayerType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12nJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19903012nJ {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final PlayerType LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19903012nJ)) {
            return false;
        }
        C19903012nJ c19903012nJ = (C19903012nJ) obj;
        return Intrinsics.areEqual(this.LIZ, c19903012nJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19903012nJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19903012nJ.LIZJ) && this.LIZLLL == c19903012nJ.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        PlayerType playerType = this.LIZLLL;
        return iHashCode3 + (playerType != null ? playerType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadPlayFailParams(url=");
        sb.append(this.LIZ);
        sb.append(", failReason=");
        sb.append(this.LIZIZ);
        sb.append(", failCode=");
        sb.append(this.LIZJ);
        sb.append(", playerType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19903012nJ(String str, String str2, Integer num, PlayerType playerType) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = playerType;
    }
}
