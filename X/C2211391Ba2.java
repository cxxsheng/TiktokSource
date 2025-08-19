package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ba2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2211391Ba2 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2211391Ba2)) {
            return false;
        }
        C2211391Ba2 c2211391Ba2 = (C2211391Ba2) obj;
        return Intrinsics.areEqual(this.LIZ, c2211391Ba2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2211391Ba2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2211391Ba2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2211391Ba2.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicChartInjectData(sessionId=");
        sb.append(this.LIZ);
        sb.append(", chartId=");
        sb.append(this.LIZIZ);
        sb.append(", musicId=");
        sb.append(this.LIZJ);
        sb.append(", firstAwemeId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2211391Ba2(String sessionId, String chartId, String musicId, String str) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(chartId, "chartId");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        this.LIZ = sessionId;
        this.LIZIZ = chartId;
        this.LIZJ = musicId;
        this.LIZLLL = str;
    }
}
