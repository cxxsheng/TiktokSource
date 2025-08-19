package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.tracker.PlayerType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12nI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19902912nI {
    public final String LIZ;
    public final PlayerType LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19902912nI)) {
            return false;
        }
        C19902912nI c19902912nI = (C19902912nI) obj;
        return Intrinsics.areEqual(this.LIZ, c19902912nI.LIZ) && this.LIZIZ == c19902912nI.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19902912nI.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PlayerType playerType = this.LIZIZ;
        int iHashCode2 = (iHashCode + (playerType == null ? 0 : playerType.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadPlaySuccessParams(url=");
        sb.append(this.LIZ);
        sb.append(", playerType=");
        sb.append(this.LIZIZ);
        sb.append(", renderTimeMs=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19902912nI(String str, PlayerType playerType, Integer num) {
        this.LIZ = str;
        this.LIZIZ = playerType;
        this.LIZJ = num;
    }
}
